# Module 7: DevOps Assignments

This repository contains the Module 7 DevOps assignments.

## Assignment 1
Enterprise CI/CD Architecture & Build Automation
Location: Assignment-1-Maven/

## Assignment 2
Advanced Jenkins Engineering & Shared Libraries
Location: Assignment-2-Jenkins/

See each assignment folder for its README and implementation documentation.

## Docker Build and Container Deployment

Docker was used to containerize the enterprise Java web application.

### Docker Image

Image Name: enterprise-app:latest

### Deployment Steps

1. Built the Maven application using mvn clean package.
2. Created a Dockerfile using Apache Tomcat as the base image.
3. Copied the generated WAR file into the Tomcat webapps directory.
4. Built the Docker image using docker build.
5. Started the container using docker run.
6. Verified the running container using docker ps.
7. Accessed the application through http://localhost:8080.

### Result

The Docker container started successfully and the enterprise web application opened successfully in the browser.

