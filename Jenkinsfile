pipeline {
    agent any

    tools {
        jdk 'jdk21'
        maven 'maven3'
    }

    stages {
        stage('Build') {
            steps {
                sh 'mvn -B clean package'
                stash name: 'app', includes: 'target/app.jar,Dockerfile'
            }
        }

        stage('SonarQube Analysis') {
            steps {
                withSonarQubeEnv('sonar-server') {
                    sh 'mvn -B org.sonarsource.scanner.maven:sonar-maven-plugin:sonar -Dsonar.projectKey=cicd-demo -Dsonar.projectName=cicd-demo'
                }
            }
        }

        stage('Docker Deploy') {
            agent { label 'docker' }
            steps {
                unstash 'app'
                sh 'docker build -t cicd-demo:latest .'
                sh 'docker rm -f cicd-demo || true'
                sh 'docker run -d --name cicd-demo --restart unless-stopped -p 8081:8080 cicd-demo:latest'
                sh 'docker image prune -f'
            }
        }
    }
}
