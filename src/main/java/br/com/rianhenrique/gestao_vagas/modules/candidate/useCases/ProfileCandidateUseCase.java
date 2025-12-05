package br.com.rianhenrique.gestao_vagas.modules.candidate.useCases;

import br.com.rianhenrique.gestao_vagas.modules.candidate.repositories.CandidateRepository;
import br.com.rianhenrique.gestao_vagas.modules.candidate.dto.ProfileCandidateResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ProfileCandidateUseCase {

    @Autowired
    private CandidateRepository candidateRepository;



    public ProfileCandidateResponseDTO execute(UUID idCandidate) {

        var candidate = this.candidateRepository.findById(idCandidate).orElseThrow(()-> {
            throw new UsernameNotFoundException("Usuário não encontrado!");
        });

        var candidateDTO = ProfileCandidateResponseDTO.builder()
                .description(candidate.getDescription())
                .username(candidate.getUsername())
                .name(candidate.getName())
                .email(candidate.getEmail())
                .candidateId(candidate.getId())
                .build();

        System.out.println("Candidato: " + candidateDTO);

        return candidateDTO;




    }
}
