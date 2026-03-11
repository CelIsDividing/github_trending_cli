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
    private int stargazers_count;
    private String language;
    private Owner owner;

    public static class Owner {
        private String login;

        public String getLogin() {
            return login;
        }

        public void setLogin(String login) {
            this.login = login;
        }
    }

    public Repository() {
    }

    public Repository(String name, String url, String description,
                     int stargazers_count, String language, Owner owner) {
        this.name = name;
        this.url = url;
        this.description = description;
        this.stargazers_count = stargazers_count;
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
        return stargazers_count;
    }

    public void setStars(int stargazers_count) {
        this.stargazers_count = stargazers_count;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public Owner getOwner() {
        return owner;
    }

    public void setOwner(Owner owner) {
        this.owner = owner;
    }

    @Override
    public String toString() {
        return "Repository{" +
                "name='" + name + '\'' +
                ", url='" + url + '\'' +
                ", description='" + description + '\'' +
                ", stars=" + stargazers_count +
                ", language='" + language + '\'' +
                ", owner='" + (owner != null ? owner.getLogin() : null) + '\'' +
                '}';
    }
}
