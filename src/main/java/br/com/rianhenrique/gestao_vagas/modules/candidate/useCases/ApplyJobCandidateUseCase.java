package br.com.rianhenrique.gestao_vagas.modules.candidate.useCases;

import br.com.rianhenrique.gestao_vagas.modules.candidate.ApplicationEntityJob;
import br.com.rianhenrique.gestao_vagas.modules.candidate.dto.ApplicationJobCandidateDTO;
import br.com.rianhenrique.gestao_vagas.modules.candidate.repositories.ApplicationEntityJobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class ApplyJobCandidateUseCase {


    @Autowired
    private ApplicationEntityJobRepository applicationEntityJobRepository;

    public ApplicationEntityJob execute(UUID candidateId, UUID jobId)  {

        var applicationJob = this.applicationEntityJobRepository.findByIdCandidateAndIdJob(candidateId,jobId);

        if(applicationJob.isPresent()) {
            throw  new RuntimeException("Você já aplicou para essa vaga!");
        }

        ApplicationEntityJob applicationEntityJob = new ApplicationEntityJob();

        applicationEntityJob.setIdJob(jobId);
        applicationEntityJob.setIdCandidate(candidateId);

        return this.applicationEntityJobRepository.save(applicationEntityJob);

    }

}
