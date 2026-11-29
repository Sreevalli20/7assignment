# Assignment 1: Enterprise CI/CD Architecture & Build Automation

## Project Overview

This project demonstrates an enterprise multi-module Java application using Maven and GitHub Actions to automate build validation, unit testing, and artifact packaging.

## Task 1: CI/CD Lifecycle Design

The CI/CD pipeline consists of six stages.

### 1. Code Checkout
GitHub stores the application source code. GitHub Actions checks out the latest code whenever a developer pushes changes.

### 2. Static Analysis
Static analysis checks source code quality and coding standards. SonarQube can be integrated to identify bugs and code-quality issues.

### 3. Build and Unit Testing
Maven compiles the Java source code. JUnit executes automated unit tests to validate application functionality. Failed tests stop the pipeline.

### 4. Artifact Packaging
Maven packages the core module as a JAR file and the web module as a WAR file.

### 5. Security Scan
OWASP Dependency-Check can scan project dependencies for known security vulnerabilities.

### 6. Deployment
After successful validation, the WAR artifact can be deployed to an application server such as Apache Tomcat.

### Feedback Loops

- Code Checkout: Build starts automatically after a GitHub push.
- Static Analysis: Developers receive feedback about code-quality problems.
- Build and Testing: Compilation and test failures are reported immediately.
- Packaging: Invalid artifacts are prevented from progressing.
- Security Scan: Vulnerable dependencies are identified for remediation.
- Deployment: Deployment failures are reported for investigation and rollback.

## CI/CD Architecture

Developer -> GitHub -> Static Analysis -> Maven Build -> JUnit Testing -> JAR/WAR Packaging -> Security Scan -> Deployment

## Task 2: Maven Build Optimization

This project uses a multi-module Maven architecture.

### Project Modules

1. Parent Module: Manages common Maven configuration.
2. core-module: Contains Java business logic and JUnit tests.
3. web-module: Contains the web application and generates a WAR artifact.

### Maven Plugins

- Maven Compiler Plugin: Compiles Java source code.
- Maven Surefire Plugin: Executes JUnit unit tests.
- Maven WAR Plugin: Packages the web application into a WAR file.

### Build Command

    mvn clean verify

### Generated Artifacts

    core-module/target/core-module-1.0.0-SNAPSHOT.jar

    web-module/target/enterprise-web.war

### Build Validation

The Maven build completed successfully for both core-module and web-module.

GitHub Actions was also executed successfully, confirming automated build validation.

## Task 3: Artifact Repository Integration

Enterprise applications use central artifact repositories such as:

- Sonatype Nexus Repository
- JFrog Artifactory

These repositories store versioned JAR and WAR files so development and deployment teams can access validated build artifacts.

### Artifact Versioning

Example:

- Group ID: com.enterprise
- Artifact ID: core-module
- Version: 1.0.0-SNAPSHOT
- Packaging: JAR

Release versions can use 1.0.0, while development versions can use 1.0.0-SNAPSHOT.

### Maven Repository Configuration

The distributionManagement section in the parent pom.xml can configure Nexus repositories.

Example:

    <distributionManagement>
        <repository>
            <id>nexus-releases</id>
            <url>https://nexus.example.com/repository/maven-releases/</url>
        </repository>
        <snapshotRepository>
            <id>nexus-snapshots</id>
            <url>https://nexus.example.com/repository/maven-snapshots/</url>
        </snapshotRepository>
    </distributionManagement>

Repository credentials should be stored securely in Maven settings.xml and GitHub Actions secrets.

### Artifact Publishing

The following Maven command publishes artifacts to a configured repository:

    mvn clean deploy

Actual publishing requires a configured and accessible Nexus or Artifactory server.

## Conclusion

This assignment demonstrates enterprise CI/CD architecture using Maven multi-module builds and GitHub Actions.

The project successfully generates JAR and WAR artifacts and validates the build through automated testing.

The proposed artifact repository integration provides a foundation for centralized artifact management and reliable enterprise software delivery.
