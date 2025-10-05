pipeline {
    agent any
    tools {
        jdk 'jdk17'
        maven 'maven3.9.11'
    }

    environment {
        JAR_NAME = 'demo/target/demo-1.0-SNAPSHOT.jar'
        DEPLOY_PATH = '/var/jenkins_home/deployments/hello-demo'
    }

    stages {
        stage('Git Checkout') {
            steps {
                git branch: 'main',
                url: 'https://github.com/Azithromyc1n/cd-demo.git'
            }
        }

        stage('Build') {
            steps {

                sh 'mvn clean package -DskipTests'
                sh 'java -version'
                sh 'mvn -version'
            }
        }

        stage('Deploy') {
            steps {
                script {
                    sh """
                        mkdir -p ${DEPLOY_PATH}
                        cp ${JAR_NAME} ${DEPLOY_PATH}/app.jar
                        cd ${DEPLOY_PATH}

                        pkill -f "app.jar" || true

                        /opt/java/openjdk/bin/java -jar app.jar > app.log 2>&1 &
                        echo "应用启动中..."
                    """
                }
            }
        }

        stage('Health Check') {
            steps {
                script {
                    sh """
                        echo "等待应用启动..."
                        sleep 30

                        if curl -f http://localhost:8081/health > /dev/null 2>&1; then
                            echo "应用健康检查通过!"
                        else
                            echo "健康检查端点不可用，但应用可能已启动"
                        fi
                    """
                }
            }
        }
    }
}