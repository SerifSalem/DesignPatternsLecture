// Menu class acts as an Observer
// It waits for updates from LoginHandler
class Menu : Observer {

    // Tracks login status
    private var loggedIn = false

    // Display the application menu
    fun showMenu() {
        println("\n--- Student University App Menu ---")
        println("1. View Courses")

        // Show different menu options
        // depending on login status
        if(loggedIn) {
            println("2. Add Student")
            println("3. View Student Records")
            println("4. Admin Settings")

        } else {
            println("2. Add Student [DISABLED]")
            println("3. View Student Records [DISABLED]")
            println("4. Admin Settings [DISABLED]")
        }
        println("5. Exit")
    }

    // Runs automatically when LoginHandler
    // sends a notification
    override fun update() {
        loggedIn = true        // Enable menu options
        println("Menu updated after login.")
    }
}