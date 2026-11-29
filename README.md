# Assignment 2: Advanced Jenkins Engineering & Shared Libraries

This project demonstrates Jenkins pipeline automation and reusable Shared Libraries.

## Project Structure

- Jenkinsfile: Declarative CI pipeline.
- vars/standardPipeline.groovy: Reusable Jenkins Shared Library.
- docs/implementation.md: Implementation documentation.
- logs/: Directory reserved for pipeline logs.

## Technologies

- Jenkins
- Groovy
- Maven
- Docker
- SonarQube
- Git

## Pipeline Stages

1. Code Checkout
2. Maven Compilation
3. JUnit Testing
4. SonarQube Analysis
5. Docker Image Building

## Error Handling

Jenkins post conditions handle successful builds, failed builds, and artifact archiving.

See docs/implementation.md for detailed implementation.
