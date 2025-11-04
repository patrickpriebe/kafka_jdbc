package debezium;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class KafkaJdbcApplication {

    public static void main(String[] args) {
        SpringApplication.run(KafkaJdbcApplication.class, args);
    }
}