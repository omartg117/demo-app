pipeline {
    agent {
        docker {
            image 'maven:3.9-eclipse-temurin-17'
            args '--network cicd-net -v maven_repo:/root/.m2'
        }
    }
    stages {
        stage('Build') {
            steps { sh 'mvn -B clean verify' }
        }
        stage('SonarQube') {
            steps {
                withCredentials([string(credentialsId: 'sonar-token', variable: 'SONAR_TOKEN')]) {
                    sh 'mvn -B org.sonarsource.scanner.maven:sonar-maven-plugin:3.11.0.3922:sonar -Dsonar.host.url=http://sonarqube:9000 -Dsonar.login=$SONAR_TOKEN'
                }
            }
        }
    }
}
