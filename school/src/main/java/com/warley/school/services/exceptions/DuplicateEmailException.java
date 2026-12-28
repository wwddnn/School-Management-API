package com.warley.school.services.exceptions;

public class DuplicateEmailException extends RuntimeException{

    public DuplicateEmailException(String msg) {
        super(msg);
    }
}
