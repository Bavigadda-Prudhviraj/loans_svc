package org.prudhviraj.loans_svc.exception;

import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = org.springframework.http.HttpStatus.CONFLICT)
public class LoanAlreadyExistsException extends RuntimeException{
    public LoanAlreadyExistsException(String message) {
        super(message);
    }
}
