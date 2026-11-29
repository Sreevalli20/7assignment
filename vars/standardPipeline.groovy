def checkoutSource() {
    checkout scm
}

def mavenBuild() {
    bat 'mvn clean verify'
}

def dockerBuild() {
    bat 'docker build -f Assignment-2-Jenkins/Dockerfile -t enterprise-app:latest .'
}
