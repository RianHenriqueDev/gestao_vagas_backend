package br.com.rianhenrique.gestao_vagas.modules.candidate.repositories;

import br.com.rianhenrique.gestao_vagas.modules.candidate.ApplicationEntityJob;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ApplicationEntityJobRepository extends JpaRepository<ApplicationEntityJob, UUID> {

    Optional<ApplicationEntityJob> findByIdCandidateAndIdJob(UUID idCandidate,UUID idJob);

}
