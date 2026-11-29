# Assignment 2: Advanced Jenkins Engineering & Shared Libraries

## Objective
Implement reusable Jenkins pipelines for enterprise applications.

## 1. Declarative Pipeline
The Jenkinsfile includes:
- Git checkout
- Maven compilation and testing
- JUnit report publishing
- SonarQube analysis
- SonarQube quality gate
- Docker image building

## 2. Shared Library
vars/standardPipeline.groovy provides reusable methods for:
- Source checkout
- Maven build and verification
- Docker image building

## 3. Error Handling and Notifications
Jenkins post conditions handle success, failure and always execution.
Slack notifications are included and require the Jenkins Slack plugin.

## 4. Artifact Archiving
JAR and WAR artifacts are archived using Jenkins archiveArtifacts.

## 5. Technologies
- Jenkins
- Groovy
- Maven
- JUnit
- SonarQube
- Docker
- Slack

## Conclusion
This assignment demonstrates reusable CI/CD automation using Jenkins Declarative Pipelines and Shared Libraries.
