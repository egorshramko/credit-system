package io.github.egorshramko.externalservice.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreditHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,
            generator = "credit_history_id_gen")
    @SequenceGenerator(name = "credit_history_id_gen",
            sequenceName = "credit_history_pkey_seq",
            allocationSize = 1)
    private Long id;

    private final LocalDateTime createdDate = LocalDateTime.now();

    @Column(name = "tin", nullable = false, unique = true)
    private String tin;

    @Column(name = "score", nullable = false)
    private Integer score;

}
