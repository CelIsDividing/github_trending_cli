# GitHub Trending Repositories CLI

A command-line tool to retrieve and display GitHub's trending repositories with filtering by time range and customizable output.

## Features

- Fetch trending repositories from GitHub
- Filter by time range: day, week, month, year
- Customize number of repositories to display
- Sort by star count
- Display repository details: name, description, stars, language
- Comprehensive error handling
- Easy-to-use command-line interface

## Prerequisites

- Java 11 or higher
- Maven 3.6 or higher

## Installation

1. Clone the repository
2. Navigate to the project directory
3. Build the project:
   ```
   mvn clean package
   ```

## Usage

```bash
java -jar target/trending-repos-cli-1.0.0-jar-with-dependencies.jar [options]
```

### Options

- `--duration <day|week|month|year>`: Time range for trending repositories (default: week)
- `--limit <number>`: Number of repositories to display (default: 10)
- `--help`: Display help message

### Examples

Show trending repositories for the month:
```bash
java -jar target/trending-repos-cli-1.0.0-jar-with-dependencies.jar --duration month
```

Show top 20 trending repositories for the day:
```bash
java -jar target/trending-repos-cli-1.0.0-jar-with-dependencies.jar --duration day --limit 20
```

## Project Structure

```
src/
├── main/
│   └── java/com/github/trending/
│       ├── cli/          # CLI entry point and argument parsing
│       ├── api/          # GitHub API client
│       └── model/        # Data model classes
└── test/
    └── java/             # Unit tests
```

## API Used

GitHub Search API: https://docs.github.com/en/rest/search/search-repos?apiVersion=latest

## Dependencies

- GSON: JSON parsing
- Apache Commons CLI: Command-line argument parsing
- Apache HttpClient5: HTTP requests

## License

MIT
