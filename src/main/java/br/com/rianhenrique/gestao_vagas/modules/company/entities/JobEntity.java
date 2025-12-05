package br.com.rianhenrique.gestao_vagas.modules.company.entities;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Entity(name = "job")
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class JobEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @JdbcTypeCode(SqlTypes.CHAR)
    @Column(columnDefinition = "varchar(36)",nullable = false,updatable = false)
    private UUID id;

    @Schema(example = "Vaga para design")
    private String description;
    @Schema(example = "GymPass, Plano de Saúde")
    private String benefits;

    @NotBlank(message = "O campo [level] não pode ficar vazio!")
    @Schema(example = "SENIOR")
    private String level;

    @ManyToOne()
    @JoinColumn(name = "company_id", insertable = false, updatable = false)
    private CompanyEntity companyEntity;

    @Column(name = "company_id",nullable = false)
    @JdbcTypeCode(SqlTypes.CHAR)
    private UUID companyId;

    @CreationTimestamp
    private LocalDateTime createdAt;
}
