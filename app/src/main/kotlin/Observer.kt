// Observer interface
// Any class that wants to receive updates
// from the LoginHandler must implement this interface
interface Observer {
    // This method runs when the observable sends a notification
    fun update()
}

