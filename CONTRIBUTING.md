# Contributing Guide

## Project Structure

```
github_trending_cli/
├── src/
│   ├── main/
│   │   └── java/com/github/trending/
│   │       ├── cli/              # CLI entry point and argument parsing
│   │       │   ├── TrendingReposCLI.java
│   │       │   ├── CommandLineParser.java
│   │       │   ├── CommandLineArgs.java
│   │       │   ├── TrendingRepositoriesFetcher.java
│   │       │   ├── RepositoryFormatter.java
│   │       │   ├── RepositorySorter.java
│   │       │   └── RepositoryLogger.java
│   │       ├── api/              # GitHub API client
│   │       │   ├── GitHubApiClient.java
│   │       │   ├── GitHubApiClientImpl.java
│   │       │   └── GitHubApiException.java
│   │       └── model/            # Data model classes
│   │           ├── Repository.java
│   │           └── RepositoryResponse.java
│   └── test/
│       └── java/                 # Unit tests (to be added)
├── pom.xml                       # Maven configuration
├── README.md                     # Project overview
├── INSTALLATION.md              # Installation guide
├── USAGE.md                      # Usage guide
└── CONTRIBUTING.md              # This file

```

## Development Setup

### Prerequisites
- Java 11 or higher
- Maven 3.6 or higher
- Git

### Clone and Build
```bash
git clone https://github.com/yourusername/github_trending_cli.git
cd github_trending_cli
mvn clean install
```

## Code Style Guidelines

- Follow Java naming conventions (camelCase for variables/methods, PascalCase for classes)
- Use meaningful variable and method names
- Add JavaDoc comments for public classes and methods
- Keep lines under 120 characters when possible
- Use proper indentation (4 spaces)

## Areas for Contribution

### 1. Enhanced Error Handling
- Add more specific error messages
- Create custom exception classes for different error scenarios
- Add retry logic for transient failures

### 2. Unit Tests
- Add comprehensive unit tests for all classes
- Use JUnit for testing
- Aim for at least 80% code coverage

### 3. Additional Features
- Add option to filter by programming language
- Add option to filter by minimum star count
- Add option to export results to CSV/JSON
- Add option for custom sorting (by date, forks, etc.)
- Add caching to reduce API calls

### 4. Performance Improvements
- Implement parallel repository fetching
- Add caching layer for API responses
- Optimize JSON parsing

### 5. Documentation
- Add more examples to USAGE.md
- Create video tutorials
- Add troubleshooting FAQ

### 6. Localization
- Translate messages to multiple languages
- Support for different date formats

## Making Changes

### 1. Create a Feature Branch
```bash
git checkout -b feature/your-feature-name
```

### 2. Make Your Changes
- Write clean, maintainable code
- Add comments for complex logic
- Test your changes thoroughly

### 3. Commit Your Changes
```bash
git add .
git commit -m "Brief description of your changes"
```

### 4. Push to Your Fork
```bash
git push origin feature/your-feature-name
```

### 5. Create a Pull Request
- Provide clear description of changes
- Reference any related issues
- Include examples of usage if applicable

## Building and Testing

### Build the Project
```bash
mvn clean package
```

### Run the Application
```bash
java -jar target/trending-repos-cli-1.0.0-jar-with-dependencies.jar --help
```

### Test Locally
```bash
java -jar target/trending-repos-cli-1.0.0-jar-with-dependencies.jar --duration day --limit 10
java -jar target/trending-repos-cli-1.0.0-jar-with-dependencies.jar --duration month --limit 20
java -jar target/trending-repos-cli-1.0.0-jar-with-dependencies.jar --duration year --limit 5
```

## Dependencies

Current dependencies are managed in `pom.xml`:
- **GSON** - JSON parsing
- **Apache Commons CLI** - Command-line parsing
- **Apache HttpClient5** - HTTP communication
- **JUnit** - Unit testing

Before adding new dependencies:
1. Consider if it's necessary for the feature
2. Check for license compatibility
3. Aim to keep the JAR size minimal

## Code Review Checklist

Before submitting a pull request, ensure:
- [ ] Code compiles without errors or warnings
- [ ] Tests pass (if applicable)
- [ ] JavaDoc is added for public methods
- [ ] Code follows project conventions
- [ ] No unused imports or variables
- [ ] Error handling is implemented
- [ ] User-facing strings are clear and helpful

## Reporting Issues

When reporting issues:
1. Describe the problem clearly
2. Include steps to reproduce
3. Specify your Java version and OS
4. Include error messages or stack traces
5. Suggest a fix if possible

## Questions?

If you have questions:
1. Check existing documentation
2. Review similar code in the project
3. Ask in a GitHub issue or discussion

## License

By contributing, you agree that your contributions will be licensed under the same license as the project (MIT).

Thank you for contributing!
