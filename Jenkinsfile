pipeline
{
    agent any
    tools
    {
        maven 'mymaven'
    }
    stages
    {
        stage ('code')
        {
            steps
            {
                git branch: 'main', url: 'https://github.com/Kav1864/employee-management-cicd.git'
            }
        }
        stage ('build')
        {
            steps
            {
                sh "mvn clean install"
            }
        }
        stage ('sonarqube')
        {
            steps
            {
                withSonarQubeEnv(installationName: 'SonarQube',credentialsId: 'sonar-token') 
                {
                    sh 'mvn org.sonarsource.scanner.maven:sonar-maven-plugin:sonar'
                }
            }
        }
        stage ('quality gate')
        {
            steps
            {
                timeout(time: 5, unit: 'MINUTES')
                {
                    waitForQualityGate abortPipeline: true
                }
            }
        }
        stage('Build Docker Image') 
        {
            steps 
            {
                sh 'docker build -t employee-management:v1 .'
            }
        }
        stage('Push Docker Image') 
        {
            steps 
            {
                withCredentials([usernamePassword(
                credentialsId: 'dockerhub-credentials',
                usernameVariable: 'DOCKER_USER',
                passwordVariable: 'DOCKER_PASS'
                )]) 
                {
                    sh '''
                        echo "$DOCKER_PASS" | docker login -u "$DOCKER_USER" --password-stdin

                        docker tag employee-management:v1 $DOCKER_USER/employee-management:v1

                        docker push $DOCKER_USER/employee-management:v1

                        docker logout
                        '''
                }
            }
        }

    }
}
