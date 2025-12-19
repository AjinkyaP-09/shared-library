// vars/sayHello.groovy
def call(String name = 'Human') {
    // The 'call' method allows you to use the filename as a command
    echo "Hello, ${name}! This message comes from a Jenkins Shared Library custom step."
    echo "I am running on the node: ${env.NODE_NAME}"
}
