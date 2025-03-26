package org.prudhviraj.loans_svc.audit;

import org.springframework.data.domain.AuditorAware;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * Implementation of AuditorAware to provide the current auditor information
 * for auditing purposes in the Loans microservice.
 */
@Component("auditAwareImpl")
public class AuditAwareImpl implements AuditorAware<String> {

    /**
     * Retrieves the current auditor.
     * In this case, it returns a fixed value "LOANS_MS" representing the Loans microservice.
     *
     * @return Optional containing the auditor name.
     */
    @Override
    public Optional<String> getCurrentAuditor() {
        return Optional.of("LOANS_MS");
    }
}
