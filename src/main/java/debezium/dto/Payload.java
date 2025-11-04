package debezium.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@ToString
public class Payload {

    private Fardo before;
    private Fardo after;
    private String op; // "c" (create), "u" (update), "d" (delete), "r" (read/snapshot)
}