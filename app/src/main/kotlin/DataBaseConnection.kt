/**
 * DatabaseConnection demonstrates the Singleton design pattern.
 *
 * The 'object' keyword ensures:
 * 1. Only ONE instance of DatabaseConnection can ever exist.
 * 2. Global access without manual instance management.
 * 3. Thread-safe initialisation by the Kotlin runtime.
 *
 * This is appropriate because a database connection represents
 * a shared resource that should not be duplicated.
 */
object DatabaseConnection {

    // Connection configuration (shared across the application)
    private val connectionUrl = "jdbc:sqlite:app.db"

    /**
     * The init block runs exactly once.
     * Its execution confirms that only a single instance is created.
     */
    init {
        println("DatabaseConnection singleton initialised")
    }

    /**
     * Simulates opening a database connection.
     * Any class can call this method without creating an instance.
     */
    fun connect() {
        println("Connecting to database at $connectionUrl")
    }
}
