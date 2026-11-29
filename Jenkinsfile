pipeline {
    agent any

    tools {
        maven 'Maven'
        jdk 'JDK17'
    }

    environment {
        SONARQUBE_ENV = 'SonarQube'
        IMAGE_NAME = 'enterprise-app'
    }

    stages {
        stage('Checkout') {
            steps {
                echo 'Checking out source code'
                checkout scm
            }
        }

        stage('Maven Compilation') {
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
                    junit '**/target/surefire-reports/*.xml'
                }
            }
        }

        stage('SonarQube Analysis') {
            steps {
                echo 'SonarQube analysis stage'
                echo 'Configure SonarQube server and scanner to activate analysis'
            }
        }

        stage('Docker Image Build') {
            steps {
                echo 'Building Docker image'
                bat 'docker build -t enterprise-app:latest .'
            }
        }
    }

    post {
        success {
            echo 'Pipeline completed successfully'
        }
        failure {
            echo 'Pipeline failed. Check console output.'
        }
        always {
            archiveArtifacts artifacts: '**/target/*.jar, **/target/*.war',
                             allowEmptyArchive: true
            echo 'Pipeline execution completed'
        }
    }
}
