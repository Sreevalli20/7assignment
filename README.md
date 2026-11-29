# Assignment 1: Enterprise CI/CD Architecture and Maven

## 1. Objective

Modernize a legacy Java application using automated CI/CD,
Maven multi-module builds, automated testing and artifact packaging.

## 2. CI/CD Architecture

Developer
   |
   v
GitHub Source Repository
   |
   v
Code Checkout
   |
   v
Static Code Analysis
   |
   v
Maven Compilation
   |
   v
JUnit Unit Testing
   |
   v
JAR and WAR Packaging
   |
   v
Security and Dependency Scanning
   |
   v
Artifact Repository (Nexus / Artifactory)
   |
   v
Deployment to Test / Production

## 3. Pipeline Stages and Feedback Loops

1. Code Checkout:
   Retrieve source code from GitHub.
   Feedback: Report checkout and branch errors.

2. Static Analysis:
   Analyze code quality using SonarQube.
   Feedback: Identify code smells, bugs and quality gate failures.

3. Build and Unit Testing:
   Maven compiles Java code and Surefire executes JUnit tests.
   Feedback: Return compiler errors and failed test reports.

4. Artifact Packaging:
   Package the core module as JAR and web module as WAR.
   Feedback: Fail the build if packaging is unsuccessful.

5. Security Scanning:
   Scan dependencies and application artifacts using
   OWASP Dependency-Check or an approved security scanner.
   Feedback: Block releases according to vulnerability policy.

6. Deployment:
   Deploy validated artifacts into the target environment.
   Feedback: Monitor deployment health and application metrics.

## 4. Maven Build Optimization

The parent POM centralizes dependency versions and plugin
configuration. The project uses Java 21, Maven Compiler Plugin,
Surefire Plugin and JUnit 5.

The project contains two modules:
- core-module: Java business logic packaged as JAR.
- web-module: Web application packaged as WAR.

The Maven reactor builds dependent modules in the correct order.

## 5. Artifact Repository Integration

Artifacts are versioned using Maven coordinates:

Group ID: com.enterprise
Artifact ID: core-module
Version: 1.0.0-SNAPSHOT
Packaging: JAR

Release versions should use fixed versions such as 1.0.0.
Development builds use SNAPSHOT versions.

Artifacts are published to Nexus or Artifactory using
mvn deploy after configuring distributionManagement
and repository credentials in Maven settings.xml.

Credentials must never be committed to GitHub.

## 6. Build Commands

mvn clean
mvn compile
mvn test
mvn package
mvn verify

## 7. Expected Artifacts

core-module/target/core-module-1.0.0-SNAPSHOT.jar
web-module/target/enterprise-web.war

## 8. GitHub Actions Integration

The workflow in .github/workflows/maven.yml automatically
checks out code, configures Java 21, builds the project,
runs unit tests and uploads the generated artifacts.

## 9. Conclusion

This implementation establishes a repeatable Maven build
process, automated unit testing, versioned artifacts and
a foundation for enterprise CI/CD automation.
