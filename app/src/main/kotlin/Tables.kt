import org.jetbrains.exposed.v1.core.Table

// Singleton Pattern:
// Table schema definition created as a single shared instance
// Kotlin 'object' keyword automatically implements the Singleton pattern
object CoursesTable : Table("courses") {
    val id = integer("id").autoIncrement()
    val title = varchar("title", 100)

    override val primaryKey = PrimaryKey(id)
}

object StudentsTable : Table("students") {
    val id = integer("id").autoIncrement()
    val name = varchar("name", 100)
    val courseId = integer("course_id")
        .references(CoursesTable.id)    // Foreign key linking Student to Course

    override val primaryKey = PrimaryKey(id)
}