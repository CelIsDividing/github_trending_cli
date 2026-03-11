package com.github.trending.cli;

import com.github.trending.model.Repository;
import java.util.List;

/**
 * Formats and displays repositories in a user-friendly format.
 */
public class RepositoryFormatter {
    private static final int MAX_DESCRIPTION_LENGTH = 70;
    private static final String SEPARATOR = "═".repeat(100);
    private static final String ROW_SEPARATOR = "─".repeat(100);

    /**
     * Displays repositories in a formatted table.
     *
     * @param repositories list of repositories to display
     */
    public void displayRepositories(List<Repository> repositories) {
        if (repositories == null || repositories.isEmpty()) {
            System.out.println("No repositories found.");
            return;
        }

        System.out.println("\n" + SEPARATOR);
        System.out.println("GitHub Trending Repositories");
        System.out.println(SEPARATOR);
        System.out.println();

        printTableHeader();

        for (int i = 0; i < repositories.size(); i++) {
            printRepositoryRow(i + 1, repositories.get(i));
            if (i < repositories.size() - 1) {
                System.out.println(ROW_SEPARATOR);
            }
        }

        System.out.println(SEPARATOR);
        System.out.println("Total repositories: " + repositories.size());
        System.out.println();
    }

    private void printTableHeader() {
        System.out.printf("%-4s %-30s %-40s %-12s %-10s%n",
            "No.", "Repository", "Description", "Stars", "Language");
        System.out.println(ROW_SEPARATOR);
    }

    private void printRepositoryRow(int number, Repository repo) {
        String ownerName = repo.getOwner() != null ? repo.getOwner().getLogin() : "Unknown";
        String repo_name = ownerName + "/" + repo.getName();
        String description = truncateDescription(repo.getDescription());
        String language = repo.getLanguage() != null ? repo.getLanguage() : "N/A";
        String stars = String.format("%,d", repo.getStars());

        System.out.printf("%-4d %-30s %-40s %-12s %-10s%n",
            number,
            truncateString(repo_name, 30),
            description,
            stars,
            truncateString(language, 10));

        if (repo.getUrl() != null) {
            System.out.println("     URL: " + repo.getUrl());
        }
    }

    /**
     * Truncates a string to the specified length.
     *
     * @param str the string to truncate
     * @param maxLength the maximum length
     * @return truncated string
     */
    private String truncateString(String str, int maxLength) {
        if (str == null) {
            return "N/A";
        }
        if (str.length() > maxLength) {
            return str.substring(0, maxLength - 3) + "...";
        }
        return str;
    }

    /**
     * Truncates description to MAX_DESCRIPTION_LENGTH.
     *
     * @param description the description to truncate
     * @return truncated description
     */
    private String truncateDescription(String description) {
        if (description == null || description.isEmpty()) {
            return "N/A";
        }
        if (description.length() > MAX_DESCRIPTION_LENGTH) {
            return description.substring(0, MAX_DESCRIPTION_LENGTH - 3) + "...";
        }
        return description;
    }
}
