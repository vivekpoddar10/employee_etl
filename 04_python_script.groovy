pipeline{
    agent any
    environment {
        PROJECT_DIR = "employee_etl"
    }
    stages{
        stage('checkout'){
            steps{
                git branch: 'main',
                    url: 'https://github.com/vivekpoddar10/jenkins_tutorial.git'
            }
        }
        stage('verify python'){
            steps{
                sh 'python3 --version'
                sh 'python3 -m pip --version'
            }
        }
        stage('install dependency'){
            steps{
                dir("${env.PROJECT_DIR}"){
                    sh 'python3 -m venv .venv'
                    sh '.venv/bin/python -m pip install --upgrade pip'
                    sh '.venv/bin/python -m pip install -r requirements.txt'
                }
            }
        }
        stage('run tests'){
            steps{
                dir("${env.PROJECT_DIR}"){
                    sh '.venv/bin/python -m pytest -v'
                }
            }
        }
        stage("run etl"){
            steps{
                dir("${env.PROJECT_DIR}"){
                    sh '.venv/bin/python src/employee_etl.py'
                }
            }
        }
    }
}