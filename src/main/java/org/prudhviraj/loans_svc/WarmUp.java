package org.prudhviraj.loans_svc;

import org.prudhviraj.loans_svc.repository.LoansRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

/**
 * Runs one harmless lookup while the service starts. The first database query is slow,
 * and without this the first customer request can exceed the gateway's 4 second limit.
 */
@Component
public class WarmUp implements ApplicationRunner {

    private final LoansRepository loansRepository;

    public WarmUp(LoansRepository loansRepository) {
        this.loansRepository = loansRepository;
    }

    @Override
    public void run(ApplicationArguments args) {
        loansRepository.findByMobileNumber("0");
    }
}
