package br.com.rianhenrique.gestao_vagas.modules.candidate.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProfileCandidateResponseDTO {

    @Schema(example = "Rian")
    private String username;
    @Schema(example = "Desenvolvedor Java")
    private String description;
    @Schema(example = "rian@gmail.com")
    private String email;
    private UUID candidateId;
    @Schema(example = "Rian Henrique")
    private String name;
}
