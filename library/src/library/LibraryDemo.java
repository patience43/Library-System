package library;

public class LibraryDemo {
    public static void main(String[] args) {
        Library myLibrary = new Library();

        // 1. Create and seed 3 Books (Demonstrating overloaded constructors)
        Book b1 = new Book("97811", "Java Programming", "Deitel");
        Book b2 = new Book("97822", "Data Structures", "Siddharth");
        Book b3 = new Book("97833", "Database Systems Architecture"); // Uses constructor 1

        myLibrary.addBook(b1);
        myLibrary.addBook(b2);
        myLibrary.addBook(b3);

        // 2. Create and seed 2 Library Members
        Member m1 = new Member("M001", "Kansiime Patience");
        Member m2 = new Member("M002", "Allan Okello");

        myLibrary.registerMember(m1);
        myLibrary.registerMember(m2);

        // 3. Print Initial State
        System.out.println("--- INITIAL STATE BEFORE LOANS ---");
        myLibrary.displayStatus();

        // 4. Perform Valid Borrow Operations
        System.out.println("--- EXECUTING TRANSACTIONS ---");
        myLibrary.lendBook("M001", "97811"); // Patience borrows Java
        myLibrary.lendBook("M002", "97822"); // Allan borrows Data Structures

        // 5. Attempt Invalid Borrow Operation (Enforcing business logic restriction)
        myLibrary.lendBook("M002", "97811"); // Allan tries to borrow Java (Should Fail!)

        // 6. Return a Book and Re-attempt Borrow
        myLibrary.returnBook("97811"); // Patience returns Java
        myLibrary.lendBook("M002", "97811"); // Allan tries to borrow Java again (Should Succeed now!)

        // 7. Print Final State
        System.out.println("\n--- FINAL STATE AFTER TRANSACTIONS ---");
        myLibrary.displayStatus();
    }
}