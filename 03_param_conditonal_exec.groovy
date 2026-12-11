pipeline{
    agent any
    parameters {
        string(
            name: 'TARGET_ENV',
            defaultValue: 'DEV',
            description: 'Select target environment'
        )
    }
    stages{
        stage('Initialization'){
            steps{
                echo "Selected environment: ${params.TARGET_ENV}"
            }
        }
        stage("Development deployment"){
            when{
                expression{
                    params.TARGET_ENV.toUpperCase() == 'DEV'
                }
            }
            steps{
                echo 'Executing Prod'
            }
        }
        stage("Testing Deployment"){
            when{
                expression{
                    params.TARGET_ENV == 'Test'
                }
            }
            steps{
                echo 'Executing Test'
            }
        }
    }
}