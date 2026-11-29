pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                checkout scm
                echo 'Source code checkout successful'
            }
        }

        stage('Maven Build') {
            steps {
                bat 'mvn clean compile'
            }
        }

        stage('Unit Testing') {
            steps {
                bat 'mvn test'
            }
            post {
                always {
                    junit testResults: '**/target/surefire-reports/*.xml',
                          allowEmptyResults: true
                }
            }
        }

        stage('SonarQube Analysis') {
            steps {
                echo 'SonarQube integration requires configured server credentials'
            }
        }

        stage('Docker Build') {
            steps {
                bat 'docker build -t enterprise-app:latest .'
            }
        }
    }

    post {
        success {
            echo 'Assignment 2 pipeline completed successfully'
        }
        failure {
            echo 'Pipeline failed. Check console output.'
        }
        always {
            archiveArtifacts artifacts: '**/target/*.jar, **/target/*.war',
                             allowEmptyArchive: true
            echo 'Pipeline execution finished'
        }
    }
}
