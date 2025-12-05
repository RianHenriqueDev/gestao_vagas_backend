package br.com.rianhenrique.gestao_vagas.modules.candidate;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import org.hibernate.validator.constraints.Length;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Entity(name = "candidate")
public class CandidateEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @JdbcTypeCode(SqlTypes.CHAR)
    @Column(columnDefinition = "varchar(36)",nullable = false,updatable = false)
    private UUID id;

    @Schema(example = "Rian Henrique",requiredMode = Schema.RequiredMode.REQUIRED,description = "Nome do Candidato")
    private String name;

    @Pattern(regexp = "^\\S*$", message = "O campo [username] não deve conter espaço")
    @Schema(example = "rian",requiredMode = Schema.RequiredMode.REQUIRED,description = "Username Candidato")
    private String username;

    @Length(min = 5, max = 100,message = "Utilize entre 5 a 100 caracteres para a senha.")
    @Schema(example = "1234@admin",minLength =  5,maxLength = 100,requiredMode = Schema.RequiredMode.REQUIRED,description = "Senha do Candidato")
    private String password;

    @Email(message = "O campo [email] deve conter um e-mail válido.")
    @Schema(example = "rian@gmail.com")
    private String email;

    @Schema(example = "Desenvolvedor Java Júnior")
    private String description;
    private String curriculum;

    @CreationTimestamp
    private LocalDateTime createdAt;

}
