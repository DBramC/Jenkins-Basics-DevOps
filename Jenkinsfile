pipeline {
    agent any

    environment {
        IMAGE = 'ghcr.io/dbramc/jenkins-basics-devops'
        GHCR = credentials('ghcr-token')
    }

    triggers {
        pollSCM('H/5 * * * *')
    }

    stages {
        stage('Hello') {
            steps {
                echo 'Hello from Jenkins'
            }
        }
        stage('Build') {
            steps {
                sh './mvnw clean package'
            }
        }
        stage('Image') {
            steps {
                sh 'docker build -t $IMAGE:$GIT_COMMIT .'
            }
        }
        stage('Push') {
            steps {
                sh 'echo $GHCR_PSW | docker login ghcr.io -u $GHCR_USR --password-stdin'
                sh 'docker push $IMAGE:$GIT_COMMIT'
            }
        }
    }
}
