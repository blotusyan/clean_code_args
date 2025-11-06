package com.objectmentor.app;

import com.objectmentor.utilities.getopts.Args;
import com.objectmentor.utilities.getopts.ArgsException;

public class CleanCodeArgsApplication {
    public static void main(String[] args) {
        try {
            Args parsedArgs = new Args("l,d*", args);
            boolean logging = parsedArgs.getBoolean('l');
            String directory = parsedArgs.getString('d');
            executeApplication(logging, directory);
        } catch (ArgsException e) {
            System.out.printf("Argument error: %s%n", e.errorMessage());
        }
    }

    private static void executeApplication(boolean logging, String directory) {
        System.out.printf("Logging enabled: %s%n", logging);
        System.out.printf("Directory: %s%n", directory);
    }
}
