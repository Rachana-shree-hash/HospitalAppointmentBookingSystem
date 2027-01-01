
pipeline {
    agent any

    environment {
        DB_URL = 'jdbc:mysql://localhost:3306/hospital_db'
    }

    stages {
        stage('Checkout') {
            steps {
                echo 'Checking out project source code'
                checkout scm
            }
        }

        stage('Build and Test') {
            steps {
                withCredentials([usernamePassword(
                    credentialsId: 'mysql-db',
                    usernameVariable: 'DB_USERNAME',
                    passwordVariable: 'DB_PASSWORD'
                )]) {
                    dir('backend') {
                        bat '"C:\\Apache Maven\\apache-maven-3.10.0\\bin\\mvn.cmd" test'
                    }
                }
            }
        }

        stage('Build Docker Image') {
            steps {
                bat 'docker build -t hospital-appointment-system:latest .'
            }
        }
    }

    post {
        success {
            echo 'CI pipeline completed successfully!'
        }
        failure {
            echo 'Pipeline failed. Check the console output.'
        }
    }
}
