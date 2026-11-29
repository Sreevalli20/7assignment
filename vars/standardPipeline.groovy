def call(Map config = [:]) {

    pipeline {
        agent any

        stages {
            stage('Checkout') {
                steps {
                    checkout scm
                }
            }

            stage('Build') {
                steps {
                    bat 'mvn clean compile'
                }
            }

            stage('Test') {
                steps {
                    bat 'mvn test'
                }
                post {
                    always {
                        junit '**/target/surefire-reports/*.xml'
                    }
                }
            }

            stage('Package') {
                steps {
                    bat 'mvn package'
                }
            }
        }

        post {
            success {
                echo 'Shared pipeline completed successfully'
            }
            failure {
                echo 'Shared pipeline failed'
            }
            always {
                archiveArtifacts artifacts: '**/target/*.jar, **/target/*.war',
                                 allowEmptyArchive: true
            }
        }
    }
}
