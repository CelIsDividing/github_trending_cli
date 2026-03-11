# Usage Guide

## Quick Start

After installation, you can immediately start using the CLI tool:

```bash
java -jar target/trending-repos-cli-1.0.0-jar-with-dependencies.jar
```

This will display the top 10 trending repositories from the past week (default settings).

## Command Line Options

### `--duration`
Specifies the time range for filtering trending repositories.

**Valid values:** `day`, `week`, `month`, `year`  
**Default:** `week`

Shows repositories that were created within the specified time range.

### `--limit`
Specifies the maximum number of repositories to display.

**Valid values:** 1-100  
**Default:** 10

### `--help`
Displays the help message.

## Examples

### Display Top 10 Trending Repositories from the Past Week (Default)
```bash
java -jar target/trending-repos-cli-1.0.0-jar-with-dependencies.jar
```

### Display Trending Repositories from the Past Day
```bash
java -jar target/trending-repos-cli-1.0.0-jar-with-dependencies.jar --duration day
```

### Display Top 20 Trending Repositories from the Past Month
```bash
java -jar target/trending-repos-cli-1.0.0-jar-with-dependencies.jar --duration month --limit 20
```

### Display Top 30 Trending Repositories from the Past Year
```bash
java -jar target/trending-repos-cli-1.0.0-jar-with-dependencies.jar --duration year --limit 30
```

### Show Trending Repositories from Today with Limit of 15
```bash
java -jar target/trending-repos-cli-1.0.0-jar-with-dependencies.jar --duration day --limit 15
```

### Display Help
```bash
java -jar target/trending-repos-cli-1.0.0-jar-with-dependencies.jar --help
```

## Output Format

The tool displays repositories in a formatted table with the following columns:

- **No.** - Sequential number of the repository
- **Repository** - Repository name in format `owner/repo-name`
- **Description** - Brief description of the repository (truncated if too long)
- **Stars** - Number of GitHub stars (formatted with commas)
- **Language** - Primary programming language
- **URL** - Direct link to the repository

### Example Output

```
════════════════════════════════════════════════════════════════════════════════════════════════════════════════════════
GitHub Trending Repositories
════════════════════════════════════════════════════════════════════════════════════════════════════════════════════════

No   Repository                     Description                              Stars        Language  
────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────
1    torvalds/linux                 Linux kernel source tree                 178,945      C       
     URL: https://github.com/torvalds/linux
────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────
2    facebook/react                 A JavaScript library for building user... 205,638      JavaScript
     URL: https://github.com/facebook/react
────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────
...
════════════════════════════════════════════════════════════════════════════════════════════════════════════════════════
Total repositories: 10
```

## Error Handling

The tool provides clear error messages for common issues:

### Invalid Duration
```
Error: Invalid duration: xyz. Valid options: day, week, month, year
```

### Invalid Limit
```
Error: Invalid limit: must be a number between 1 and 100
```

### Network Error
```
Error: Network error: Connection timeout
```

### GitHub API Rate Limit
```
Error: Rate limit exceeded. Please try again later.
```

The GitHub API allows unauthenticated requests with a rate limit. If you hit the limit, wait for it to reset (typically one hour).

## Features

### Star Count Sorting
Repositories are automatically sorted by star count in descending order, showing the most popular projects first.

### No Authentication Required
The tool works with public GitHub repositories without requiring authentication. This means:
- No API keys needed
- No GitHub account required
- Immediate usage after installation

### Time-Based Filtering
Filter repositories by creation date over different time periods:
- **Day** - Last 24 hours
- **Week** - Last 7 days
- **Month** - Last 30 days
- **Year** - Last 365 days

### Detailed Repository Information
Each repository shows:
- Owner and repository name
- Description
- Star count (total number of stars)
- Primary programming language
- Direct link to GitHub repository

## Tips and Tricks

### Creating Results to a File
Redirect output to a file for later review:

```bash
java -jar target/trending-repos-cli-1.0.0-jar-with-dependencies.jar --duration month > trending.txt
```

### Creating a Shell Alias (Linux/macOS)
Add to your `.bashrc` or `.zshrc`:

```bash
alias trending='java -jar /path/to/trending-repos-cli-1.0.0-jar-with-dependencies.jar'
```

Then use simply: `trending --duration month --limit 20`

### Combining with grep to Find Specific Languages
On Unix-like systems, pipe the output to grep:

```bash
java -jar target/trending-repos-cli-1.0.0-jar-with-dependencies.jar --duration month | grep "Python"
```

## Limitations

1. **No Authentication** - Limited to public repositories only
2. **GitHub API Rate Limit** - Unauthenticated requests are limited to ~60 per hour
3. **Per-Page Limit** - GitHub API returns maximum 100 results per request; the tool limits to this accordingly
4. **Description Truncation** - Descriptions longer than 70 characters are truncated in the display

## API Information

This tool uses the GitHub REST API v3:
- **Endpoint** - https://api.github.com/search/repositories
- **Authentication** - Not required for public data
- **Rate Limit** - 60 requests per hour (unauthenticated)
- **Documentation** - https://docs.github.com/en/rest/search/search-repos

## Feedback and Issues

For issues, feature requests, or feedback:
1. Check the [README.md](README.md) for project information
2. Review error messages carefully
3. Check internet connectivity if you encounter network errors
4. Wait before retrying if you see rate limit errors

## Next Steps

- See [README.md](README.md) for project overview
- See [INSTALLATION.md](INSTALLATION.md) for installation instructions
- Check out the [GitHub repository](https://github.com) for source code
