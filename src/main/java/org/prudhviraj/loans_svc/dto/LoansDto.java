package org.prudhviraj.loans_svc.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Data;

/**
 * DTO for Loan information.
 * This class holds validation constraints and OpenAPI annotations for API documentation.
 */
@Schema(
        name = "Loans",
        description = "Schema to hold Loan information"
)
@Data
public class LoansDto {

    /**
     * Mobile number of the customer.
     * Must be a 10-digit number starting with 6, 7, 8, or 9.
     */
    @Schema(
            description = "10-digit mobile number of the customer, starting with 6, 7, 8, or 9",
            example = "6302610681"
    )
    @NotBlank(message = "Mobile number is required")
    @Pattern(
            regexp = "^[6-9]\\d{9}$",
            message = "Invalid mobile number. It should be 10 digits and start with 6, 7, 8, or 9."
    )
    private String mobileNumber;

    /**
     * Unique loan number of the customer.
     * Must be exactly 12 digits.
     */
    @Schema(
            description = "Loan Number of the customer",
            example = "548732457654"
    )
    @NotEmpty(message = "Loan number cannot be null or empty")
    @Pattern(
            regexp = "^[0-9]{12}$",
            message = "Loan number must be 12 digits"
    )
    private String loanNumber;

    /**
     * Type of the loan, e.g., Home Loan, Personal Loan.
     */
    @Schema(
            description = "Type of the loan. Allowed values: Home Loan, Personal Loan, Education Loan, Vehicle Loan, Business Loan",
            example = "Personal Loan"
    )
    @NotEmpty(message = "Loan type is required and must be one of the predefined loan types")
    @Pattern(
            regexp = "Home Loan|Personal Loan|Education Loan|Vehicle Loan|Business Loan",
            message = "Invalid loan type. Allowed values: Home Loan, Personal Loan, Education Loan, Vehicle Loan, Business Loan"
    )
    private String loanType;



    /**
     * Total loan amount sanctioned.
     * Must be greater than zero.
     */
    @Schema(
            description = "Total loan amount",
            example = "100000"
    )
    @Positive(message = "Total loan amount should be greater than zero")
    private int totalLoan;

    /**
     * Amount paid by the customer towards the loan.
     * Must be zero or a positive value.
     */
    @Schema(
            description = "Total loan amount paid",
            example = "1000"
    )
    @PositiveOrZero(message = "Total loan amount paid should be equal to or greater than zero")
    private int amountPaid;

    /**
     * Outstanding amount yet to be paid.
     * Must be zero or a positive value.
     */
    @Schema(
            description = "Total outstanding amount against a loan",
            example = "99000"
    )
    @PositiveOrZero(message = "Total outstanding amount should be equal to or greater than zero")
    private int outstandingAmount;
}
