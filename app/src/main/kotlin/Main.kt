fun main() {
    val loginHandler = LoginHandler()   // Create the observable object
    val menu = Menu()                   // Create the observer object
    val loginScreen = LoginScreen()     // Create the login screen object

    // Subscribe the Menu observer to the LoginHandler observable
    loginHandler.addObserver(menu)

    // Display menu before login (Some options are disabled)
    println("Before login:")
    menu.showMenu()

    // Ask the user to enter username and password
    val username = loginScreen.getUsername()
    val password = loginScreen.getPassword()

    // Check login using entered details
    // If login succeeds, observers are notified
    loginHandler.login(username, password)

    // Display menu again after login
    // Observer updates enable extra options
    println("\nAfter login:")
    menu.showMenu()
}

