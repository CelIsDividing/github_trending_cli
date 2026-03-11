package com.github.trending.cli;

/**
 * Represents parsed command-line arguments.
 */
public class CommandLineArgs {
    private final String duration;
    private final int limit;
    private final boolean helpRequested;

    public CommandLineArgs(String duration, int limit, boolean helpRequested) {
        this.duration = duration;
        this.limit = limit;
        this.helpRequested = helpRequested;
    }

    public String getDuration() {
        return duration;
    }

    public int getLimit() {
        return limit;
    }

    public boolean isHelpRequested() {
        return helpRequested;
    }
}
