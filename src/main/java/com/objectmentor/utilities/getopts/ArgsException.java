package com.objectmentor.utilities.getopts;

public class ArgsException extends Exception {
    private final String errorMessage;

    public ArgsException(String errorMessage) {
        super(errorMessage);
        this.errorMessage = errorMessage;
    }

    public String errorMessage() {
        return errorMessage;
    }
}
