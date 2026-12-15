pipeline {
    agent none

    tools {
        jdk 'jdk21'
        maven 'maven3'
    }

    environment {
        IMAGE = 'ahmad0070/cicd-demo'
    }

    stages {
        stage('Build') {
            agent { label 'built-in' }
            steps {
                sh 'mvn -B clean package'
                stash name: 'app', includes: 'target/app.jar,Dockerfile'
            }
        }

        stage('SonarQube Analysis') {
            agent { label 'built-in' }
            steps {
                withSonarQubeEnv('sonar-server') {
                    sh 'mvn -B org.sonarsource.scanner.maven:sonar-maven-plugin:sonar -Dsonar.projectKey=cicd-demo -Dsonar.projectName=cicd-demo'
                }
            }
        }

        stage('Docker Build and Push') {
            agent { label 'docker' }
            steps {
                unstash 'app'
                withCredentials([usernamePassword(credentialsId: 'dockerhub-creds', usernameVariable: 'DH_USER', passwordVariable: 'DH_PASS')]) {
                    sh 'echo "$DH_PASS" | docker login -u "$DH_USER" --password-stdin'
                    sh 'docker build -t $IMAGE:latest -t $IMAGE:$BUILD_NUMBER .'
                    sh 'docker push $IMAGE:latest'
                    sh 'docker push $IMAGE:$BUILD_NUMBER'
                    sh 'docker logout'
                }
            }
        }

        stage('Deploy') {
            agent { label 'docker' }
            steps {
                sh 'docker rm -f cicd-demo || true'
                sh 'docker run -d --name cicd-demo --restart unless-stopped -p 8081:8080 $IMAGE:latest'
                sh 'docker image prune -f'
            }
        }
    }
}
