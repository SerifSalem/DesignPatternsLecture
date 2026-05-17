fun main() {
    // Both calls reference the SAME singleton instance
    DatabaseConnection.connect()
    DatabaseConnection.connect()
}
