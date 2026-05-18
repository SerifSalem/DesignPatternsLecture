// Handles user input only
class LoginScreen {
    fun getUsername(): String {
        print("Enter username: ")
        return readln()
    }

    fun getPassword(): String {
        print("Enter password: ")
        return readln()
    }
}

