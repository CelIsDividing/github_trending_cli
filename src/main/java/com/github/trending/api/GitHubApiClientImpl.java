package com.github.trending.api;

import com.github.trending.model.Repository;
import com.github.trending.model.RepositoryResponse;
import com.google.gson.Gson;
import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.HttpEntity;
import org.apache.hc.core5.http.io.entity.EntityUtils;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

/**
 * Implementation of GitHubApiClient using GitHub REST API.
 *
 * Fetches trending repositories from GitHub Search API based on
 * creation date and star count.
 */
public class GitHubApiClientImpl implements GitHubApiClient {
    private static final String GITHUB_API_BASE_URL = "https://api.github.com/search/repositories";
    private static final Gson gson = new Gson();

    @Override
    public List<Repository> fetchTrendingRepositories(String duration, int limit) throws GitHubApiException {
        try {
            String query = buildSearchQuery(duration, limit);
            String url = GITHUB_API_BASE_URL + "?" + query;

            String jsonResponse = fetchFromGitHub(url);
            RepositoryResponse response = gson.fromJson(jsonResponse, RepositoryResponse.class);

            if (response == null || response.getItems() == null) {
                throw new GitHubApiException("Failed to parse GitHub API response");
            }

            return response.getItems();

        } catch (GitHubApiException e) {
            throw e;
        } catch (Exception e) {
            throw new GitHubApiException("Error fetching trending repositories: " + e.getMessage(), e);
        }
    }

    /**
     * Builds the search query parameters for GitHub API.
     *
     * Uses creation date to determine trending repositories within a specified time range.
     * Results are sorted by star count in descending order.
     *
     * @param duration the time range (day, week, month, year)
     * @param limit the maximum number of repositories to return
     * @return URL encoded query string
     */
    private String buildSearchQuery(String duration, int limit) {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime sinceDate;

        switch (duration.toLowerCase()) {
            case "day":
                sinceDate = now.minus(1, ChronoUnit.DAYS);
                break;
            case "week":
                sinceDate = now.minus(7, ChronoUnit.DAYS);
                break;
            case "month":
                sinceDate = now.minus(30, ChronoUnit.DAYS);
                break;
            case "year":
                sinceDate = now.minus(365, ChronoUnit.DAYS);
                break;
            default:
                sinceDate = now.minus(7, ChronoUnit.DAYS);
        }

        // Format date as YYYY-MM-DD
        String dateStr = String.format("%04d-%02d-%02d",
            sinceDate.getYear(),
            sinceDate.getMonthValue(),
            sinceDate.getDayOfMonth());

        // Search query: repositories created after specified date, sorted by stars
        String searchQuery = String.format("created:>%s", dateStr);
        
        try {
            return String.format("q=%s&sort=stars&order=desc&per_page=%d",
                URLEncoder.encode(searchQuery, StandardCharsets.UTF_8),
                Math.min(limit, 100));
        } catch (Exception e) {
            // Fallback without encoding (should not happen)
            return String.format("q=%s&sort=stars&order=desc&per_page=%d",
                searchQuery, Math.min(limit, 100));
        }
    }

    /**
     * Fetches data from GitHub API endpoint.
     *
     * @param url the API endpoint URL
     * @return JSON response as string
     * @throws GitHubApiException if HTTP request fails
     */
    private String fetchFromGitHub(String url) throws GitHubApiException {
        try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
            HttpGet httpGet = new HttpGet(url);

            // Set User-Agent header (required by GitHub API)
            httpGet.setHeader("User-Agent", "GitHubTrendingCLI/1.0");
            httpGet.setHeader("Accept", "application/vnd.github.v3+json");

            return httpClient.execute(httpGet, response -> {
                try {
                    int statusCode = response.getCode();

                    if (statusCode == 200) {
                        HttpEntity entity = response.getEntity();
                        if (entity != null) {
                            return EntityUtils.toString(entity, StandardCharsets.UTF_8);
                        }
                        throw new GitHubApiException("Empty response from GitHub API");
                    } else if (statusCode == 403) {
                        throw new GitHubApiException("Rate limit exceeded. Please try again later.");
                    } else if (statusCode == 422) {
                        throw new GitHubApiException("Invalid search query. Please check your parameters.");
                    } else {
                        throw new GitHubApiException("GitHub API error: HTTP " + statusCode);
                    }
                } catch (GitHubApiException e) {
                    throw new RuntimeException(e);
                }
            });

        } catch (RuntimeException e) {
            if (e.getCause() instanceof GitHubApiException) {
                throw (GitHubApiException) e.getCause();
            }
            throw new GitHubApiException("Network error: " + e.getMessage(), e);
        } catch (Exception e) {
            throw new GitHubApiException("Network error: " + e.getMessage(), e);
        }
    }
}
