package br.com.rianhenrique.gestao_vagas.modules.candidate;


import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcType;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Entity(name = "application_job")
public class ApplicationEntityJob {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @JdbcTypeCode(SqlTypes.CHAR)
    @Column(columnDefinition = "varchar(36)",nullable = false,updatable = false)
    private UUID idApplicationJob;

    @JdbcTypeCode(SqlTypes.CHAR)
    @Column(columnDefinition = "varchar(36)",nullable = false,updatable = false)
    private UUID idCandidate;

    @JdbcTypeCode(SqlTypes.CHAR)
    @Column(columnDefinition = "varchar(36)",nullable = false,updatable = false)
    private UUID idJob;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(columnDefinition = "varchar(20)",nullable = false,updatable = false)
    private status applicationAproved = status.PENDING;


    enum status
    {
        APPROVED,
        REJECTED,
        PENDING
    }

}
