package com.github.trending.cli;

/**
 * Simple logger for the application.
 */
public class RepositoryLogger {
    private static final String INFO_PREFIX = "[INFO] ";
    private static final String ERROR_PREFIX = "[ERROR] ";

    public void logInfo(String message) {
        System.out.println(INFO_PREFIX + message);
    }

    public void logError(String message) {
        System.err.println(ERROR_PREFIX + message);
    }
}
