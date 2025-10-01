fun main() {
    val phoneBook = mutableMapOf<String, String>()
    var keepRunning = true
    
    while(keepRunning) {
        println("\n\n=== Contact List ===")
        println("1 - Add contact")
        println("2 - List contacts")
        println("3 - Remove contact")
        println("4 - Exit")
        print("User input: ")
        
        when(readLine()) {
            "1" -> {
                print("Name: ")
                val name = readLine().toString()
                
                print("Phone: ")
                val phone = readLine().toString()
                
                phoneBook[name] = phone
                
                println("Contact added!")
            }
            "2" -> {
                print("\n--- Contacts ---")
                
                if(phoneBook.isEmpty()) println("\nContacts not found!")
                else phoneBook.forEach { (name, phone) -> println("\n$name -> $phone") }
            }
            "3" -> {
                print("Enter a name to delete: ")
                val name = readLine().toString()
                
                if(phoneBook.remove(name) != null) println("Contact removed!")
                else println("Contact not found!")
            }
            "4" -> {
                keepRunning = false
                println("Exiting program...")
            }
            else -> println("Invalid option!")
        }
    }
}
