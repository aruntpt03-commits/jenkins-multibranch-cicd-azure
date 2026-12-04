pipeline{
    agent any

        stages {

            stage('Checkout') {
                steps {
                    echo 'Checking out Source Code'
                }
            }

            stage('Compile') {
                steps {
                    echo 'Compiling Java Application'
                    sh 'mvn -B clean compile'
                }
            }

            stage('Review') {
                steps {
                    echo 'Performing Code Quality Checks'
                }
            }

            stage('Test') {
                steps {
                    echo 'Running Unit Tests'
                }
            }

            stage('Package') {
                steps {
                    echo 'Packaging Application'
                }
            }

            stage('Deploy') {
                steps {
                    echo 'Deploying Application'
                }
            }
        }
}

