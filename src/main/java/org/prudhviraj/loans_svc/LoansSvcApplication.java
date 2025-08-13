package org.prudhviraj.loans_svc;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.prudhviraj.loans_svc.dto.LoansContactInfoDto;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing(auditorAwareRef = "auditAwareImpl")
@EnableConfigurationProperties(LoansContactInfoDto.class)
@EnableFeignClients
@OpenAPIDefinition(
        info = @Info(
                title = "Loans Service",
                description = "Loans Service API Documentation",
                version = "v1",
                contact = @Contact(
                        name = "Bavigadda Prudhviraj",
                        email = "prudhviraj729@gmail.com",
                        url = "https://www.linkedin.com/in/bavigadda-prudhviraj-822568210/"
                ),
                license = @License(
                        name = "Apache 2.0",
                        url = "https://www.apache.org/licenses/LICENSE-2.0"
                )
        ),
        externalDocs = @ExternalDocumentation(
                description = "GitHub Repository",
                url = "https://github.com/Bavigadda-Prudhviraj"
        )
)

public class LoansSvcApplication {

    public static void main(String[] args) {
        SpringApplication.run(LoansSvcApplication.class, args);
    }

}
