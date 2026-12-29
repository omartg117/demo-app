pipeline {
    agent any
    environment {
        IMAGE = 'kingwzx/backend'
    }
    stages {
        stage('Build and SonarQube') {
            agent {
                docker {
                    image 'maven:3.9-eclipse-temurin-17'
                    args '--network cicd-net -v maven_repo:/root/.m2'
                    reuseNode true
                }
            }
            steps {
                sh 'mvn -B clean verify'
                withCredentials([string(credentialsId: 'sonar-token', variable: 'SONAR_TOKEN')]) {
                    sh 'mvn -B org.sonarsource.scanner.maven:sonar-maven-plugin:3.11.0.3922:sonar -Dsonar.host.url=http://sonarqube:9000 -Dsonar.login=$SONAR_TOKEN'
                }
            }
        }
        stage('Docker build and push') {
            steps {
                withCredentials([usernamePassword(credentialsId: 'dockerhub-creds', usernameVariable: 'DOCKER_USER', passwordVariable: 'DOCKER_PASS')]) {
                    sh 'echo "$DOCKER_PASS" | docker login -u "$DOCKER_USER" --password-stdin'
                    sh 'docker build -t $IMAGE:$BUILD_NUMBER -t $IMAGE:latest .'
                    sh 'docker push $IMAGE:$BUILD_NUMBER'
                    sh 'docker push $IMAGE:latest'
                }
            }
        }
        stage('Trigger deploy') {
            steps {
                build job: 'infra-deploy', wait: false
            }
        }
    }
}
