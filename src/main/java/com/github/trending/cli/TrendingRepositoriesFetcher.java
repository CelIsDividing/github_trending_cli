package com.github.trending.cli;

import com.github.trending.api.GitHubApiClient;
import com.github.trending.api.GitHubApiClientImpl;
import com.github.trending.api.GitHubApiException;
import com.github.trending.model.Repository;
import java.util.List;

/**
 * Fetches trending repositories from GitHub and displays them.
 *
 * Orchestrates the process of API calls, sorting, and formatting output.
 */
public class TrendingRepositoriesFetcher {
    private final GitHubApiClient apiClient;
    private final RepositoryFormatter formatter;
    private final RepositoryLogger logger;

    public TrendingRepositoriesFetcher() {
        this(new GitHubApiClientImpl(), new RepositoryFormatter(), new RepositoryLogger());
    }

    /**
     * Constructor for dependency injection (useful for testing).
     *
     * @param apiClient the API client implementation
     * @param formatter the formatter implementation
     * @param logger the logger implementation
     */
    public TrendingRepositoriesFetcher(GitHubApiClient apiClient, 
                                       RepositoryFormatter formatter,
                                       RepositoryLogger logger) {
        this.apiClient = apiClient;
        this.formatter = formatter;
        this.logger = logger;
    }

    /**
     * Fetches and displays trending repositories.
     *
     * @param args command-line arguments containing duration and limit
     */
    public void fetchAndDisplay(CommandLineArgs args) {
        try {
            logger.logInfo("Fetching trending repositories for the " + args.getDuration() + "...");

            List<Repository> repositories = apiClient.fetchTrendingRepositories(
                args.getDuration(),
                args.getLimit()
            );

            if (repositories == null || repositories.isEmpty()) {
                System.out.println("No trending repositories found for the specified time range.");
                return;
            }

            logger.logInfo("Found " + repositories.size() + " repositories. Sorting and displaying...");

            // Sort by stars (already sorted by GitHub API, but we apply limit here)
            repositories = RepositorySorter.limit(repositories, args.getLimit());

            // Display the results
            formatter.displayRepositories(repositories);

            logger.logInfo("Successfully displayed trending repositories.");

        } catch (GitHubApiException e) {
            System.err.println("Error: " + e.getMessage());
            logger.logError("Failed to fetch trending repositories: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Unexpected error: " + e.getMessage());
            logger.logError("Unexpected error occurred: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

