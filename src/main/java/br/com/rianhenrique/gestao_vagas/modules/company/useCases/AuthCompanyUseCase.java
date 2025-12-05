package br.com.rianhenrique.gestao_vagas.modules.company.useCases;

import br.com.rianhenrique.gestao_vagas.modules.company.dto.AuthCompanyDTO;
import br.com.rianhenrique.gestao_vagas.modules.company.dto.AuthCompanyResponseDTO;
import br.com.rianhenrique.gestao_vagas.modules.company.repositories.CompanyRepository;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import lombok.AllArgsConstructor;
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
public class AuthCompanyUseCase {

    // Dessa forma ele pega dentro do arquivos de configurações igual a .env do javascript mas no JAVA é application.properties
    @Value("${security.token.secret}")
    private String secretKey;
    @Autowired
    private CompanyRepository companyRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public AuthCompanyResponseDTO execute(AuthCompanyDTO authCompanyDTO) throws AuthenticationException {

        var company = this.companyRepository.findByUsername(authCompanyDTO.getUsername()).orElseThrow(()-> {
            throw new UsernameNotFoundException("Username/password incorrect.");
        });


        // Verificr a senha se são iguais
    var passwordMatches = this.passwordEncoder.matches(authCompanyDTO.getPassword(),company.getPassword());

    // Se não for igual -> Erro
    if (!passwordMatches) {
        throw new AuthenticationException();
    }

    // Se for igual -> Gerar Token
        Algorithm algorithm = Algorithm.HMAC256(secretKey);

    var expiresIn = Instant.now().plus(Duration.ofHours(2));

    var roles = Arrays.asList("COMPANY");
        var token = JWT.create()
                .withIssuer("javagas")
                .withExpiresAt(expiresIn)
                .withClaim("roles", roles)
                .withSubject(company.getId().toString()).sign(algorithm);

       var authCompanyResponseDTO = AuthCompanyResponseDTO.builder().accessToken(token).roles(roles).expiresIn(expiresIn.toEpochMilli()).build();
        return authCompanyResponseDTO;
    }
}
