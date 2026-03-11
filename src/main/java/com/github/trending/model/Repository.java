package com.github.trending.model;

/**
 * Represents a GitHub repository.
 *
 * Contains essential information about a repository such as
 * name, description, stars, and programming language.
 */
public class Repository {
    private String name;
    private String url;
    private String description;
    private int stars;
    private String language;
    private String owner;

    public Repository() {
    }

    public Repository(String name, String url, String description,
                     int stars, String language, String owner) {
        this.name = name;
        this.url = url;
        this.description = description;
        this.stars = stars;
        this.language = language;
        this.owner = owner;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getStars() {
        return stars;
    }

    public void setStars(int stars) {
        this.stars = stars;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    @Override
    public String toString() {
        return "Repository{" +
                "name='" + name + '\'' +
                ", url='" + url + '\'' +
                ", description='" + description + '\'' +
                ", stars=" + stars +
                ", language='" + language + '\'' +
                ", owner='" + owner + '\'' +
                '}';
    }
}
