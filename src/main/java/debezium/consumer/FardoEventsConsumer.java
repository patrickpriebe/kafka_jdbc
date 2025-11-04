package debezium.consumer;

import debezium.dto.DebeziumMessage;
import debezium.dto.NotificacaoFardoDTO;
import debezium.dto.Payload;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class FardoEventsConsumer {

    private static final Logger logger = LoggerFactory.getLogger(FardoEventsConsumer.class);

    private static final String TOPICO_NOTIFICACOES = "notificacoes";

    private final ObjectMapper objectMapper;
    private final KafkaTemplate<String, NotificacaoFardoDTO> kafkaTemplate;

    public FardoEventsConsumer(ObjectMapper objectMapper, KafkaTemplate<String, NotificacaoFardoDTO> kafkaTemplate) {
        this.objectMapper = objectMapper;
        this.kafkaTemplate = kafkaTemplate;
    }

    @KafkaListener(topics = "recebimento_server.public.recebimento", groupId = "fardo-transformer-group")
    public void processarEventoFardo(@org.springframework.messaging.handler.annotation.Payload(required = false) String debeziumMessageJson) {

        if (debeziumMessageJson == null) {
            logger.info("Mensagem 'tombstone' (payload nulo) recebida e ignorada com sucesso.");
            return;
        }

        try {
            DebeziumMessage debeziumMessage = objectMapper.readValue(debeziumMessageJson, DebeziumMessage.class);

            Payload payload = debeziumMessage.getPayload();

            if (payload == null) {
                logger.info("Mensagem com payload interno nulo, ignorando.");
                return;
            }

            NotificacaoFardoDTO notificacao = null;
            String operacao = payload.getOp();
            String cartela = null;


            if ("c".equals(operacao) || "r".equals(operacao)) {
                cartela = payload.getAfter().getCartela();
                notificacao = new NotificacaoFardoDTO("INSERT", cartela);
            } else if ("u".equals(operacao)) {
                cartela = payload.getAfter().getCartela();
                notificacao = new NotificacaoFardoDTO("UPDATE", cartela);
            } else if ("d".equals(operacao)) {
                cartela = payload.getBefore().getCartela();
                notificacao = new NotificacaoFardoDTO("DELETE", cartela);
            }

            if (notificacao != null) {
                kafkaTemplate.send(TOPICO_NOTIFICACOES, cartela, notificacao);
                logger.info(">>> Evento transformado e enviado para o tópico [{}]: Operação={}, Cartela={}",
                        TOPICO_NOTIFICACOES,
                        notificacao.getOperacao(),
                        notificacao.getCartela());
            }

        } catch (Exception e) {
            logger.error("!! ERRO ao processar evento do Debezium: {}", e.getMessage(), e);
        }
    }
}