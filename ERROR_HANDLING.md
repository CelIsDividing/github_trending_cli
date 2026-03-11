# Error Handling Guide

## Overview

The GitHub Trending Repositories CLI includes comprehensive error handling for various failure scenarios. This guide explains how errors are handled and what to do when you encounter them.

## Error Types

### 1. Command-Line Arguments Errors

#### Invalid Duration
**Error Message:**
```
Error: Invalid duration: xyz. Valid options: day, week, month, year
```

**Cause:** You provided an invalid time range value.

**Solution:**
- Use only these values: `day`, `week`, `month`, or `year`
- Example: `--duration week`

#### Invalid Limit
**Error Message:**
```
Error: Invalid limit: must be a number between 1 and 100
```

**Cause:** The limit value is not a valid number or is outside the allowed range.

**Solution:**
- Provide a number between 1 and 100
- Example: `--limit 20`

#### Missing Required Arguments
**Error Message:**
```
Error: Failed to parse command-line arguments
```

**Cause:** Arguments were not formatted correctly.

**Solution:**
- Use the correct format: `--duration <value> --limit <number>`
- Use `--help` to see the correct syntax

### 2. GitHub API Errors

#### Rate Limit Exceeded
**Error Message:**
```
Error: Rate limit exceeded. Please try again later.
```

**Cause:** You exceeded the GitHub API rate limit (60 requests per hour for unauthenticated access).

**Solution:**
- Wait for the rate limit to reset (typically 1 hour)
- Implement caching if running the tool frequently
- Consider using GitHub authentication for higher limits

#### Invalid Search Query
**Error Message:**
```
Error: Invalid search query. Please check your parameters.
```

**Cause:** The generated search query was invalid.

**Solution:**
- This is usually an internal error - please report it on GitHub
- Try using different parameters (e.g., different duration or limit)

### 3. Network Errors

#### Connection Timeout
**Error Message:**
```
Error: Network error: Connection timeout
```

**Cause:** The tool could not establish a connection to GitHub.

**Solution:**
- Check your internet connection
- Verify GitHub is not down (check https://www.githubstatus.com/)
- Try again after a few moments
- Check if your network firewall blocks access to api.github.com

#### Unknown Network Error
**Error Message:**
```
Error: Network error: [specific error message]
```

**Cause:** Various network-related issues (DNS resolution, SSL errors, etc.).

**Solution:**
- Check your internet connection
- Verify you can access GitHub.com in your browser
- Check system proxy settings if behind a corporate firewall
- Try using a different network if available

### 4. Response Parsing Errors

#### Empty Response
**Error Message:**
```
Error: Empty response from GitHub API
```

**Cause:** GitHub API returned an empty response.

**Solution:**
- This is rare - try again
- Check if the time range is too restrictive (e.g., `--duration day` might return few results early in the day)

#### Failed to Parse Response
**Error Message:**
```
Error: Failed to parse GitHub API response
```

**Cause:** The API response format was unexpected.

**Solution:**
- This is usually a temporary issue
- Try again after a moment
- Report the issue on GitHub if it persists

### 5. HTTP Status Code Errors

#### HTTP 403 (Forbidden)
**Error Message:**
```
Error: Rate limit exceeded. Please try again later.
```

**Solution:** See "Rate Limit Exceeded" section above.

#### HTTP 422 (Unprocessable Entity)
**Error Message:**
```
Error: Invalid search query. Please check your parameters.
```

**Solution:** See "Invalid Search Query" section above.

#### HTTP 500+ (Server Errors)
**Error Message:**
```
Error: GitHub API error: HTTP 500
```

**Cause:** GitHub's server encountered an error.

**Solution:**
- GitHub services might be experiencing issues
- Check https://www.githubstatus.com/ for status
- Try again later

## Unexpected Errors

If you encounter an unexpected error with a stack trace:

1. **Note the exact error message** - Include this in any bug report
2. **Record the stack trace** - This helps developers diagnose the issue
3. **Note your environment:**
   - Java version: `java -version`
   - Operating System
   - Parameters you used
4. **Report on GitHub** - Create an issue with all the above information

## Prevention Tips

### 1. Verify Arguments Before Running
```bash
java -jar target/trending-repos-cli-1.0.0-jar-with-dependencies.jar --help
```

### 2. Start with Default Parameters
```bash
# This uses --duration week and --limit 10
java -jar target/trending-repos-cli-1.0.0-jar-with-dependencies.jar
```

### 3. Handle Rate Limiting
- Avoid running the tool repeatedly in quick succession
- Implement a delay between runs if automating
- Consider authenticated API access for higher limits

### 4. Check Internet Connectivity
```bash
# On Windows
ping github.com

# On Linux/macOS
ping github.com
```

### 5. Use Timeouts for Automation
If using the tool in scripts, include reasonable timeouts.

## Getting Help

1. **Check this guide** - Most issues are documented here
2. **Review USAGE.md** - For correct usage examples
3. **Check GitHub Issues** - Your issue might already be reported
4. **Create a new issue** - Include:
   - Error message
   - Stack trace (if available)
   - Your parameters
   - Environment information
   - Steps to reproduce

## Debugging

If you're developing or debugging the tool:

### Enable Verbose Output
Add debug logging by modifying `RepositoryLogger.java`:

```java
// Add a debug level
public void logDebug(String message) {
    System.out.println("[DEBUG] " + message);
}
```

### Use System Properties

Create a test script to trace execution:

```bash
java -Duser.language=en \
     -jar target/trending-repos-cli-1.0.0-jar-with-dependencies.jar \
     --duration day
```

### Network Debugging

Check if api.github.com is reachable:

```bash
# Windows
nslookup api.github.com

# Linux/macOS
nslookup api.github.com
```

## Common Scenarios

### Scenario 1: Just Installed, Getting Errors
1. Verify Java is installed: `java -version`
2. Verify Maven built successfully: Check for `target/` folder
3. Verify jar exists: `ls target/*with-dependencies.jar`
4. Try the help command first: `java -jar ... --help`

### Scenario 2: Works Once, Fails Next Time
- **Likely:** Hit rate limit API limit
- **Solution:** Wait an hour or authenticate with GitHub

### Scenario 3: Specific Duration Has No Results
- **Likely:** Time range is too restrictive
- **Solution:** Try a longer duration (e.g., use `--duration month` instead of `--duration day`)

### Scenario 4: Different Results Each Run
- **Expected behavior:** GitHub's trending changes over time
- **This is normal:** Different repositories may enter the trending list

## Support

- **Documentation:** See README.md, USAGE.md, INSTALLATION.md
- **Issues:** Report on GitHub with full details
- **Contributing:** See CONTRIBUTING.md if you want to help fix issues
