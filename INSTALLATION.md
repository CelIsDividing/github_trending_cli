# Installation Guide

## Prerequisites

Before installing the GitHub Trending Repositories CLI, ensure you have the following installed:

### Required
- **Java Development Kit (JDK)** 11 or higher
  - Download from: https://www.oracle.com/java/technologies/downloads/
  - Verify installation: `java -version`
  
- **Maven** 3.6 or higher
  - Download from: https://maven.apache.org/download.cgi
  - Installation guide: https://maven.apache.org/install.html
  - Verify installation: `mvn -version`

## Installation Steps

### 1. Clone or Download the Repository

```bash
git clone https://github.com/yourusername/github_trending_cli.git
cd github_trending_cli
```

### 2. Build the Project

Use Maven to build the project:

```bash
mvn clean package
```

This command will:
- Clean the target directory
- Compile all Java source files
- Run tests (if any)
- Package the application into a JAR file with all dependencies

The compiled JAR file will be located at:
```
target/trending-repos-cli-1.0.0-jar-with-dependencies.jar
```

### 3. Verify Installation

To verify the installation was successful, run the help command:

```bash
java -jar target/trending-repos-cli-1.0.0-jar-with-dependencies.jar --help
```

You should see the help message displayed.

## Troubleshooting

### Maven not found
- Ensure Maven is installed and added to your system PATH
- On Windows, set the `M2_HOME` environment variable
- On macOS/Linux, add Maven bin directory to PATH: `export PATH=$PATH:/path/to/maven/bin`

### Java not found
- Ensure JDK (not JRE) is installed
- Set `JAVA_HOME` environment variable pointing to your JDK installation
- On Windows: `set JAVA_HOME=C:\Program Files\Java\jdk-11`
- On macOS/Linux: `export JAVA_HOME=/Library/Java/JavaVirtualMachines/jdk-11.jdk/Contents/Home`

### Build failures
- Delete the `target` directory and try again: `mvn clean package`
- Check that you have internet connection (Maven downloads dependencies from online repository)
- Update Maven: `mvn -v` followed by `mvn wrapper:wrapper` to use Maven wrapper

## Optional: Create an Executable Script

### On Windows
Create a file named `trending-repos.bat`:
```batch
@echo off
java -jar path\to\trending-repos-cli-1.0.0-jar-with-dependencies.jar %*
```

Then run: `trending-repos.bat --help`

### On macOS/Linux
Create a file named `trending-repos`:
```bash
#!/bin/bash
java -jar /path/to/trending-repos-cli-1.0.0-jar-with-dependencies.jar "$@"
```

Make it executable:
```bash
chmod +x trending-repos
```

Then run: `./trending-repos --help`

## Next Steps

After successful installation, see [USAGE.md](USAGE.md) for how to use the CLI tool.
