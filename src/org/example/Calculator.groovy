// src/org/example/Calculator.groovy
package org.example

class Calculator implements Serializable {
    def steps

    // We pass 'steps' (the Jenkins pipeline context) so we can use echo, sh, etc.
    Calculator(steps) {
        this.steps = steps
    }

    def add(int a, int b) {
        int result = a + b
        steps.echo "Calculator Logic: ${a} + ${b} = ${result}"
        return result
    }
}
