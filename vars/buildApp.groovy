def call() {
    echo "Building Application..."

    sh 'mvn clean install'
}
