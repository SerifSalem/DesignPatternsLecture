import org.jetbrains.exposed.v1.jdbc.Database
import org.jetbrains.exposed.v1.jdbc.SchemaUtils
import org.jetbrains.exposed.v1.jdbc.transactions.transaction

// Singleton Pattern:
// Database setup created as a single shared instance
// Kotlin 'object' keyword automatically implements the Singleton pattern
object DatabaseManager {

    fun init() {
        Database.connect(
            url = "jdbc:sqlite:university.db",
            driver = "org.sqlite.JDBC"
        )

        transaction {
            SchemaUtils.create(CoursesTable, StudentsTable)
        }
    }
}

