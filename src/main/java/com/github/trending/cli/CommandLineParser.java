package com.github.trending.cli;

import org.apache.commons.cli.*;

/**
 * Parses command-line arguments for the trending repositories CLI.
 *
 * Supports options:
 * - --duration: Time range (day, week, month, year)
 * - --limit: Number of repositories to display
 * - --help: Display help message
 */
public class CommandLineParser {
    private static final String DURATION_OPTION = "duration";
    private static final String LIMIT_OPTION = "limit";
    private static final String HELP_OPTION = "help";

    private static final String DEFAULT_DURATION = "week";
    private static final int DEFAULT_LIMIT = 10;

    private static final String[] VALID_DURATIONS = {"day", "week", "month", "year"};

    /**
     * Parses command-line arguments.
     *
     * @param args the command-line arguments
     * @return parsed CommandLineArgs
     * @throws IllegalArgumentException if arguments are invalid
     */
    public CommandLineArgs parse(String[] args) throws IllegalArgumentException {
        Options options = buildOptions();
        org.apache.commons.cli.CommandLineParser cliParser = new DefaultParser();

        try {
            CommandLine cmd = cliParser.parse(options, args);

            // Check for help
            if (cmd.hasOption(HELP_OPTION)) {
                return new CommandLineArgs(null, 0, true);
            }

            // Parse duration
            String duration = DEFAULT_DURATION;
            if (cmd.hasOption(DURATION_OPTION)) {
                duration = cmd.getOptionValue(DURATION_OPTION).toLowerCase();
                if (!isValidDuration(duration)) {
                    throw new IllegalArgumentException(
                        "Invalid duration: " + duration + ". Valid options: day, week, month, year");
                }
            }

            // Parse limit
            int limit = DEFAULT_LIMIT;
            if (cmd.hasOption(LIMIT_OPTION)) {
                try {
                    limit = Integer.parseInt(cmd.getOptionValue(LIMIT_OPTION));
                    if (limit <= 0 || limit > 100) {
                        throw new NumberFormatException();
                    }
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException(
                        "Invalid limit: must be a number between 1 and 100");
                }
            }

            return new CommandLineArgs(duration, limit, false);

        } catch (ParseException e) {
            throw new IllegalArgumentException("Failed to parse command-line arguments: " + e.getMessage());
        }
    }

    private Options buildOptions() {
        Options options = new Options();

        options.addOption(Option.builder()
            .longOpt(DURATION_OPTION)
            .hasArg()
            .argName("day|week|month|year")
            .desc("Time range for trending repositories (default: week)")
            .build());

        options.addOption(Option.builder()
            .longOpt(LIMIT_OPTION)
            .hasArg()
            .argName("number")
            .desc("Number of repositories to display (1-100, default: 10)")
            .build());

        options.addOption(Option.builder()
            .longOpt(HELP_OPTION)
            .desc("Display this help message")
            .build());

        return options;
    }

    private boolean isValidDuration(String duration) {
        for (String validDuration : VALID_DURATIONS) {
            if (validDuration.equals(duration)) {
                return true;
            }
        }
        return false;
    }
}
