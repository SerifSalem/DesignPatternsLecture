// Observable interface
// The observable object stores observers and sends updates to them
interface Observable {

    // Add an observer to the list
    fun addObserver(observer: Observer)

    // Notify all observers
    fun notifyObservers()
}

