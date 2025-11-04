package debezium.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@ToString
public class Fardo {

    private String cartela;

    @JsonProperty("seq_portao")
    private Integer seqPortao;

    @JsonProperty("seq_movimento")
    private Integer seqMovimento;

    private Integer ordem;

    @JsonProperty("seq_classe_compra")
    private Long seqClasseCompra;

    @JsonProperty("seq_classe_compra_inicial")
    private Long seqClasseCompraInicial;

    @JsonProperty("preco_classe_compra")
    private BigDecimal precoClasseCompra;

    @JsonProperty("seq_classe_interna")
    private Long seqClasseInterna;

    @JsonProperty("cartela_interna")
    private String cartelaInterna;

    @JsonProperty("cod_desconto")
    private Long codDesconto;

    @JsonProperty("cod_tara")
    private Long codTara;

    @JsonProperty("cod_observacao")
    private Long codObservacao;

    @JsonProperty("peso_balanca")
    private BigDecimal pesoBalanca;

    @JsonProperty("peso_tara")
    private BigDecimal pesoTara;

    @JsonProperty("peso_bruto")
    private BigDecimal pesoBruto;

    @JsonProperty("peso_desconto")
    private BigDecimal pesoDesconto;

    @JsonProperty("peso_liquido")
    private BigDecimal pesoLiquido;

    @JsonProperty("preco_liquido_compra")
    private BigDecimal precoLiquidoCompra;

    @JsonProperty("cod_apontador_compra")
    private Long codApontadorCompra;

    @JsonProperty("cod_classificador_compra")
    private Long codClassificadorCompra;

    @JsonProperty("cod_apontador_interna")
    private Long codApontadorInterna;

    @JsonProperty("cod_classificador_interna")
    private Long codClassificadorInterna;

    @JsonProperty("updated_compra_at")
    private Instant updatedCompraAt;

    @JsonProperty("updated_interna_at")
    private Instant updatedInternaAt;

    @JsonProperty("updated_processado_at")
    private Instant updatedProcessadoAt;

    @JsonProperty("updated_at")
    private Instant updatedAt;

    @JsonProperty("seq_fardo")
    private Integer seqFardo;

    @JsonProperty("status_compra")
    private String statusCompra;

    private boolean enabled;
}