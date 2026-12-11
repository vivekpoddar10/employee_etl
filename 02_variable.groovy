// variable defined outside the pipeline code are accessible across the whole pipeline
def record_count = 10

pipeline{
    agent any
    // defining environment variable available across all the stages
    environment{
        PROJECT_NAME = 'Employee ETL'
        SOURCE = 'HR_DATABASE'
    }
    // defining stages of pipeline
    stages{
        stage('Initialization'){
            steps{
                echo "Project: ${env.PROJECT_NAME}"
                echo "Source: ${env.SOURCE}"
            }
        }
        stage('Execution'){
            steps{
                script{
                    // this variable has scope to the script block only and will not be accessible outside the block
                    def execution_count = 5000
                    echo "Processing ${execution_count} records"
                }
            }
        }
        stage('Processing'){
            steps{
                echo "Processing ${record_count} records"
            }
        }
    }
}