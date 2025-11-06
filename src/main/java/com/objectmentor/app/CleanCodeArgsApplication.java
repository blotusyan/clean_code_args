package com.objectmentor.app;

import com.objectmentor.utilities.getopts.Args;
import com.objectmentor.utilities.getopts.ArgsException;

public class CleanCodeArgsApplication {
    public static void main(String[] args) {
        try {
            Args parsedArgs = new Args("l", args);
            boolean logging = parsedArgs.getBoolean('l');
            executeApplication(logging);
        } catch (ArgsException e) {
            System.out.printf("Argument error: %s%n", e.errorMessage());
        }
    }

    private static void executeApplication(boolean logging) {
        System.out.printf("Logging enabled: %s%n", logging);
    }
}
