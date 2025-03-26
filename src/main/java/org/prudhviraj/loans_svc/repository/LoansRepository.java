package org.prudhviraj.loans_svc.repository;

import org.prudhviraj.loans_svc.entity.Loans;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository interface for Loans entity.
 * Provides database operations for managing loan records.
 */
@Repository
public interface LoansRepository extends JpaRepository<Loans, Long> {

    /**
     * Finds a loan record by the customer's mobile number.
     *
     * @param mobileNumber the mobile number associated with the loan
     * @return an Optional containing the loan details if found
     */
    Optional<Loans> findByMobileNumber(String mobileNumber);

    /**
     * Finds a loan record by the loan number.
     *
     * @param loanNumber the unique loan number
     * @return an Optional containing the loan details if found
     */
    Optional<Loans> findByLoanNumber(String loanNumber);
}
