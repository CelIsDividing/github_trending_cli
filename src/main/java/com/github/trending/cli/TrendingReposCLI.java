package com.github.trending.cli;

/**
 * Main entry point for the GitHub Trending Repositories CLI tool.
 *
 * This application fetches and displays trending GitHub repositories
 * based on user-specified criteria like time range and result limit.
 */
public class TrendingReposCLI {

    private static final String VERSION = "1.0.0";

    public static void main(String[] args) {
        try {
            CommandLineParser parser = new CommandLineParser();
            CommandLineArgs cliArgs = parser.parse(args);

            if (cliArgs.isHelpRequested()) {
                printHelp();
                System.exit(0);
            }

            TrendingRepositoriesFetcher fetcher = new TrendingRepositoriesFetcher();
            fetcher.fetchAndDisplay(cliArgs);

        } catch (IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
            printHelp();
            System.exit(1);
        } catch (Exception e) {
            System.err.println("Unexpected error: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }

    private static void printHelp() {
        System.out.println("GitHub Trending Repositories CLI v" + VERSION);
        System.out.println();
        System.out.println("Usage: trending-repos [options]");
        System.out.println();
        System.out.println("Options:");
        System.out.println("  --duration <day|week|month|year>  Time range for trending repos (default: week)");
        System.out.println("  --limit <number>                 Number of repos to display (default: 10)");
        System.out.println("  --help                           Display this help message");
        System.out.println();
        System.out.println("Examples:");
        System.out.println("  java -jar trending-repos-cli-1.0.0-jar-with-dependencies.jar --duration month");
        System.out.println("  java -jar trending-repos-cli-1.0.0-jar-with-dependencies.jar --duration day --limit 20");
    }
}
