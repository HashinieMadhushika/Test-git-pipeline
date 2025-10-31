pipeline {
    agent any

    stages {
        stage('Print Hello World') {
            steps {
                echo 'Hello, World!'
            }
        }
        stage('Run hellow_world.py') {
            steps {
                script {
                    if (isUnix()) {
                        // use python3 on Unix agents
                        sh 'python3 hellow_world.py'
                    } else {
                        // Windows agents use bat
                        bat 'python hellow_world.py'
                    }
                }
            }
        }
    }
}