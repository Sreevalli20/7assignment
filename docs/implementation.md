# Assignment 2: Advanced Jenkins Engineering & Shared Libraries

## 1. Declarative Pipeline

The Jenkinsfile implements an automated CI pipeline using Jenkins Declarative Pipeline syntax.

Pipeline stages:

1. Checkout - Retrieves source code from Git.
2. Maven Compilation - Compiles Java source files.
3. Unit Testing - Executes tests using Maven Surefire.
4. SonarQube Analysis - Provides a stage for code quality analysis.
5. Docker Image Build - Builds a Docker container image.

## 2. Jenkins Shared Library

The vars/standardPipeline.groovy file contains reusable Jenkins pipeline logic.

It provides:

- Source code checkout.
- Maven compilation.
- Unit testing.
- Artifact packaging.
- Build result handling.

Multiple microservice repositories can reuse this library.

## 3. Error Handling and Notifications

The Jenkinsfile uses post conditions:

- success: Reports successful pipeline execution.
- failure: Reports pipeline failures.
- always: Archives generated artifacts.

Slack notifications can be integrated using the Jenkins Slack Notification plugin and configured credentials.

## 4. SonarQube Integration

SonarQube can analyze code quality and enforce quality gates after configuring the Jenkins SonarQube server and scanner.

## 5. Docker Integration

Docker builds a container image using the project Dockerfile.

## Conclusion

This assignment demonstrates Jenkins Declarative Pipelines, reusable Shared Libraries, automated Maven testing, Docker image building, and pipeline error handling.
