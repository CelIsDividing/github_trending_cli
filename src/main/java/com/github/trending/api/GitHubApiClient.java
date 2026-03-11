package com.github.trending.api;

import com.github.trending.model.Repository;
import java.util.List;

/**
 * Interface for GitHub API client.
 *
 * Defines the contract for fetching trending repositories from GitHub.
 */
public interface GitHubApiClient {
    /**
     * Fetches trending repositories for a given time range.
     *
     * @param duration the time range (day, week, month, year)
     * @param limit the maximum number of repositories to fetch
     * @return list of Repository objects
     * @throws GitHubApiException if API call fails
     */
    List<Repository> fetchTrendingRepositories(String duration, int limit) throws GitHubApiException;
}
