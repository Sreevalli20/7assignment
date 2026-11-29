node {
    stage('Checkout') {
        echo 'Assignment 2 source checkout'
    }

    stage('Maven Build') {
        bat 'mvn -B clean package'
    }

    stage('Unit Tests') {
        junit '**/target/surefire-reports/*.xml'
    }

    stage('Docker Build') {
        bat 'docker build -t enterprise-app:latest .'
    }

    stage('Success') {
        echo 'Assignment 2 pipeline completed!'
    }

    archiveArtifacts artifacts: '**/target/*.jar, **/target/*.war', allowEmptyArchive: true
}