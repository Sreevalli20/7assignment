def call(Map config = [:]) {
    pipeline {
        agent any

        options {
            timestamps()
            disableConcurrentBuilds()
        }

        environment {
            APP_IMAGE = 'enterprise-app'
        }

        stages {
            stage('Checkout') {
                steps {
                    checkout scm
                    echo 'Source code checkout completed'
                }
            }

            stage('Maven Build') {
                steps {
                    sh 'mvn -B clean compile'
                }
            }

            stage('JUnit Tests') {
                steps {
                    sh 'mvn -B test'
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
                    withSonarQubeEnv('SonarQube') {
                        sh 'mvn -B sonar:sonar'
                    }
                }
            }

            stage('Quality Gate') {
                steps {
                    timeout(time: 5, unit: 'MINUTES') {
                        waitForQualityGate abortPipeline: true
                    }
                }
            }

            stage('Docker Build') {
                steps {
                    sh 'docker build -f Assignment-2-Jenkins/Dockerfile -t enterprise-app:latest .'
                }
            }
        }

        post {
            success {
                echo 'SUCCESS: Complete CI pipeline finished!'
                script {
                    try {
                        slackSend(
                            channel: '#jenkins',
                            message: "SUCCESS: ${env.JOB_NAME} #${env.BUILD_NUMBER}"
                        )
                    } catch (err) {
                        echo "Slack notification unavailable: ${err}"
                    }
                }
            }

            failure {
                echo 'FAILURE: Check Jenkins console output'
                script {
                    try {
                        slackSend(
                            channel: '#jenkins',
                            message: "FAILURE: ${env.JOB_NAME} #${env.BUILD_NUMBER} - ${env.BUILD_URL}"
                        )
                    } catch (err) {
                        echo "Slack notification unavailable: ${err}"
                    }
                }
            }

            always {
                archiveArtifacts(
                    artifacts: '**/target/*.jar, **/target/*.war, **/target/surefire-reports/*.xml, **/*.log',
                    allowEmptyArchive: true
                )
                echo 'Pipeline execution completed.'
            }
        }
    }
}