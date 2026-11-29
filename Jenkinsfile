pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                echo 'Source code checked out by Jenkins SCM'
            }
        }

        stage('Maven Build') {
            steps {
                bat 'mvn -B clean package'
            }
        }

        stage('Unit Tests') {
            steps {
                junit '**/target/surefire-reports/*.xml'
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
            echo 'Assignment 2 pipeline completed successfully!'
        }
        failure {
            echo 'Pipeline failed. Check console output.'
        }
        always {
            archiveArtifacts artifacts: '**/target/*.jar, **/target/*.war', allowEmptyArchive: true
        }
    }
}