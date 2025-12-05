package br.com.rianhenrique.gestao_vagas.modules.candidate.useCases;

import br.com.rianhenrique.gestao_vagas.modules.candidate.repositories.CandidateRepository;
import br.com.rianhenrique.gestao_vagas.modules.candidate.dto.AuthCandidateRequestDTO;
import br.com.rianhenrique.gestao_vagas.modules.candidate.dto.AuthCandidateResponseDTO;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.naming.AuthenticationException;
import java.time.Duration;
import java.time.Instant;
import java.util.Arrays;

@Service
public class AuthCandidateUseCase {

    @Value("${security.token.candidate.secret}")
    private String secretKey;

    @Autowired
    private CandidateRepository candidateRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    public AuthCandidateResponseDTO execute(AuthCandidateRequestDTO authCandidateRequestDTO) throws AuthenticationException {

        var candidate = this.candidateRepository.findByUsername(authCandidateRequestDTO.username()).orElseThrow(()-> {
            throw new UsernameNotFoundException("Username/password incorrect.");
        });

        var passwordMatches = this.passwordEncoder.matches(authCandidateRequestDTO.password(), candidate.getPassword());

        if (!passwordMatches) {
            throw new AuthenticationException();
        }

        Algorithm algorithm = Algorithm.HMAC256(secretKey);

        var roles = Arrays.asList("CANDIDATE");

        var expiresIn = Instant.now().plus(Duration.ofHours(1));
        var token = JWT.create()
                .withIssuer("javavagas")
                .withExpiresAt(expiresIn)
                .withSubject(candidate.getId().toString())
                .withClaim("roles", roles)
                .sign(algorithm);

        var authCandidateToken = AuthCandidateResponseDTO.builder().accessToken(token).roles(roles).expiresIn(expiresIn.toEpochMilli()).build();

        return authCandidateToken;

    }
}
