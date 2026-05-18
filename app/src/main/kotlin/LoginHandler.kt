// LoginHandler is the concrete implementation of the Observable interface.
// It controls login and notifies observers when login is successful
class LoginHandler : Observable {

    // List storing all observer objects
    private val observers = mutableListOf<Observer>()

    // Add observer objects to the list
    override fun addObserver(observer: Observer) {
        observers.add(observer)
    }

    // Notify all observers
    override fun notifyObservers() {
        observers.forEach {
            // Call update() on each observer
            it.update()
        }
    }

    // Login function
    fun login(username: String, password: String) {
        // Simple username/password check
        if(username == "admin" &&
            password == "admin") {
            println("\nLogin successful.")
            // Notify all observers
            notifyObservers()
        } else {
            println("\nLogin failed.")
        }
    }
}

