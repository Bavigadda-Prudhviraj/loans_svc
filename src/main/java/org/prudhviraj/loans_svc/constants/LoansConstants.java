package org.prudhviraj.loans_svc.constants;

public final class LoansConstants {

    private LoansConstants() {
        // restrict instantiation
    }

    // Loan Types
    public static final String HOME_LOAN = "Home Loan";
    public static final String PERSONAL_LOAN = "Personal Loan";
    public static final String EDUCATION_LOAN = "Education Loan";
    public static final String VEHICLE_LOAN = "Vehicle Loan";
    public static final String BUSINESS_LOAN = "Business Loan";

    // Loan Amount Limits
    public static final int NEW_LOAN_LIMIT = 1_00_000;
    public static final int MAX_LOAN_LIMIT = 50_00_000;
    public static final int MIN_LOAN_AMOUNT = 10_000;

    // HTTP Status Codes & Messages
    public static final String STATUS_201 = "201";
    public static final String MESSAGE_201 = "Loan created successfully";

    public static final String STATUS_200 = "200";
    public static final String MESSAGE_200 = "Request processed successfully";

    public static final String STATUS_204 = "204";
    public static final String MESSAGE_204 = "No Content. The request was successful, but no data to return.";

    public static final String STATUS_400 = "400";
    public static final String MESSAGE_400 = "Bad Request. Please check the request parameters.";

    public static final String STATUS_404 = "404";
    public static final String MESSAGE_404 = "Loan record not found.";

    public static final String STATUS_417 = "417";
    public static final String MESSAGE_417_UPDATE = "Update operation failed. Please try again or contact Dev team.";
    public static final String MESSAGE_417_DELETE = "Delete operation failed. Please try again or contact Dev team.";

    public static final String STATUS_500 = "500";
    public static final String MESSAGE_500 = "An internal server error occurred. Please contact support.";

    // Validation Messages
    public static final String INVALID_MOBILE_NUMBER = "Invalid mobile number. It should be 10 digits and start with 6, 7, 8, or 9.";
    public static final String INVALID_LOAN_NUMBER = "Loan number must be exactly 12 digits.";
    public static final String INVALID_LOAN_TYPE = "Loan type must be one of Home Loan, Personal Loan, Education Loan, Vehicle Loan, or Business Loan.";
    public static final String INSUFFICIENT_LOAN_AMOUNT = "Loan amount must be at least " + MIN_LOAN_AMOUNT + " INR.";
}

