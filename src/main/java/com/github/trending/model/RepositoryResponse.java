package com.github.trending.model;

import java.util.List;

/**
 * Represents the response from the GitHub Search API.
 */
public class RepositoryResponse {
    private int total_count;
    private boolean incomplete_results;
    private List<Repository> items;

    public RepositoryResponse() {
    }

    public int getTotalCount() {
        return total_count;
    }

    public void setTotalCount(int total_count) {
        this.total_count = total_count;
    }

    public boolean isIncompleteResults() {
        return incomplete_results;
    }

    public void setIncompleteResults(boolean incomplete_results) {
        this.incomplete_results = incomplete_results;
    }

    public List<Repository> getItems() {
        return items;
    }

    public void setItems(List<Repository> items) {
        this.items = items;
    }
}
