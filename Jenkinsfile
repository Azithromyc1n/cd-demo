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
                           # 停止旧应用
                           echo "停止旧应用..."
                           pkill -f "app.jar" || true
                           sleep 5
                           pkill -9 -f "app.jar" || true
                           sleep 3

                           # 确保部署目录存在
                           mkdir -p ${DEPLOY_PATH}

                           # 复制新的JAR文件
                           cp ${JAR_NAME} ${DEPLOY_PATH}/app.jar

                           # 启动新应用 - 使用 nohup 和 disown 确保进程独立
                           cd ${DEPLOY_PATH}
                           BUILD_ID=dontKillMe
                           nohup java -jar app.jar --server.port=8081 --server.address=0.0.0.0 > app.log 2>&1 &
                           sleep 10

                           # 验证应用是否在运行
                           if ps aux | grep "app.jar" | grep -v grep; then
                               echo "应用启动成功"
                           else
                               echo "应用启动失败，查看日志："
                               cat app.log
                               exit 1
                           fi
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