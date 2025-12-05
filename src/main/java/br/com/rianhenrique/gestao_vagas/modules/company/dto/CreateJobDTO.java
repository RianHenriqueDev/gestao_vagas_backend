package br.com.rianhenrique.gestao_vagas.modules.company.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class CreateJobDTO {

    @Schema(example = "Vaga para pessoal PCD Júnior",requiredMode = Schema.RequiredMode.REQUIRED)
    private String description;
    @Schema(example = "Júnior",requiredMode = Schema.RequiredMode.REQUIRED)
    private String level;
    @Schema(example = "Vale alimentação e refeição, Day OFF",requiredMode = Schema.RequiredMode.REQUIRED)
    private String benefits;
}
