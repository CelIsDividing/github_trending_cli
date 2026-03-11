package com.github.trending.cli;

import com.github.trending.model.Repository;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Handles sorting operations for repositories.
 */
public class RepositorySorter {

    /**
     * Sorts repositories by star count in descending order.
     *
     * @param repositories the list of repositories to sort
     * @return sorted list
     */
    public static List<Repository> sortByStars(List<Repository> repositories) {
        if (repositories == null) {
            return Collections.emptyList();
        }
        repositories.sort((r1, r2) -> Integer.compare(r2.getStars(), r1.getStars()));
        return repositories;
    }

    /**
     * Sorts repositories by name in ascending order.
     *
     * @param repositories the list of repositories to sort
     * @return sorted list
     */
    public static List<Repository> sortByName(List<Repository> repositories) {
        if (repositories == null) {
            return Collections.emptyList();
        }
        repositories.sort(Comparator.comparing(Repository::getName));
        return repositories;
    }

    /**
     * Sorts repositories by programming language.
     *
     * @param repositories the list of repositories to sort
     * @return sorted list
     */
    public static List<Repository> sortByLanguage(List<Repository> repositories) {
        if (repositories == null) {
            return Collections.emptyList();
        }
        repositories.sort(Comparator.comparing(r -> r.getLanguage() != null ? r.getLanguage() : ""));
        return repositories;
    }

    /**
     * Limits the list to the specified number of items.
     *
     * @param repositories the list of repositories
     * @param limit the maximum number of items to keep
     * @return limited list
     */
    public static List<Repository> limit(List<Repository> repositories, int limit) {
        if (repositories == null) {
            return Collections.emptyList();
        }
        return repositories.subList(0, Math.min(limit, repositories.size()));
    }
}
