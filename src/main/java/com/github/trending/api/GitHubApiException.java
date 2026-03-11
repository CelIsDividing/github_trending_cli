package com.github.trending.api;

/**
 * Exception thrown when GitHub API calls fail.
 */
public class GitHubApiException extends Exception {
    public GitHubApiException(String message) {
        super(message);
    }

    public GitHubApiException(String message, Throwable cause) {
        super(message, cause);
    }
}
