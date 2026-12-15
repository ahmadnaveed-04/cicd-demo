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
            }
        }

        stage('SonarQube Analysis') {
            steps {
                withSonarQubeEnv('sonar-server') {
                    sh 'mvn -B sonar:sonar -Dsonar.projectKey=cicd-demo -Dsonar.projectName=cicd-demo'
                }
            }
        }
    }
}
