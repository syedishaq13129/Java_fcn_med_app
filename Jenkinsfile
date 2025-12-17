pipeline {
    agent any
    
    environment {
        AWS_REGION = 'ap-south-1'
        ECR_REGISTRY = '737185589565.dkr.ecr.ap-south-1.amazonaws.com'
        APP_REPO = 'app_front_repo'
        DB_REPO = 'app_db_repo'
        APP_IMAGE_TAG = 'app_front_ecr'
        DB_IMAGE_TAG = 'mysql_8.0'
    }
    
    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }
        
        stage('Build Application') {
            steps {
                sh '''
                    mvn clean package -DskipTests
                '''
            }
        }
        
        stage('Build Docker Images') {
            steps {
                script {
                    // Build app image
                    sh '''
                        docker build -t movieflix-app .
                        docker tag movieflix-app:latest ${ECR_REGISTRY}/${APP_REPO}:${APP_IMAGE_TAG}
                    '''
                }
            }
        }
        
        stage('Login to ECR') {
            steps {
                sh '''
                    aws ecr get-login-password --region ${AWS_REGION} | docker login --username AWS --password-stdin ${ECR_REGISTRY}
                '''
            }
        }
        
        stage('Push to ECR') {
            steps {
                sh '''
                    docker push ${ECR_REGISTRY}/${APP_REPO}:${APP_IMAGE_TAG}
                '''
            }
        }
        
        stage('Deploy Application') {
            steps {
                sh '''
                    # Stop existing container if running
                    docker stop movieflix-container || true
                    docker rm movieflix-container || true
                    
                    # Run new container
                    docker run -d --name movieflix-container -p 8080:8080 ${ECR_REGISTRY}/${APP_REPO}:${APP_IMAGE_TAG}
                '''
            }
        }
    }
    
    post {
        always {
            sh 'docker system prune -f'
        }
        success {
            echo 'MovieFlix deployment successful!'
        }
        failure {
            echo 'MovieFlix deployment failed!'
        }
    }
}
