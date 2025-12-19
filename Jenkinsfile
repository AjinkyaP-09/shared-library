// Example Jenkinsfile
@Library('my-shared-library') _ // The underscore is important to import everything

import org.example.Calculator

pipeline {
    agent any // This will run on your slave node container

    stages {
        stage('Demo Custom Step') {
            steps {
                // Calling the file from vars/sayHello.groovy
                sayHello('Jenkins Learner')
            }
        }
        stage('Demo Class Logic') {
            steps {
                script {
                    // Instantiating the class from src/
                    def calc = new Calculator(steps)
                    def sum = calc.add(10, 20)
                    echo "The final sum retrieved from the class is: ${sum}"
                }
            }
        }
    }
}
