package library;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// --- BOOK CLASS ---
class Book {
    private String isbn;
    private String title;
    private String author;
    private boolean available;

    // Constructor 1: Basic tracking
    public Book(String isbn, String title) {
        this(isbn, title, "Unknown Author"); // Chains to constructor 2
    }

    // Constructor 2: Overloaded comprehensive definition
    public Book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.available = true; // Default status is available
    }

    // Encapsulated Accessor/Mutator Pairs
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    @Override
    public String toString() {
        return String.format("Book [ISBN: %s, Title: '%s', Author: %s, Available: %b]", 
                isbn, title, author, available);
    }
}

// --- LOAN CLASS ---
class Loan {
    private Member member;
    private Book book;
    private LocalDate borrowDate;
    private LocalDate dueDate;

    public Loan(Member member, Book book) {
        this.member = member;
        this.book = book;
        this.borrowDate = LocalDate.now();
        this.dueDate = LocalDate.now().plusDays(14); // 2-week standard loan period
    }

    public Member getMember() { return member; }
    public Book getBook() { return book; }
    public LocalDate getBorrowDate() { return borrowDate; }
    public LocalDate getDueDate() { return dueDate; }

    @Override
    public String toString() {
        return String.format("Loan [Book: '%s' -> Member: %s, Due: %s]", 
                book.getTitle(), member.getName(), dueDate);
    }
}

// --- MEMBER CLASS ---
class Member {
    private String memberId;
    private String name;
    private List<Loan> currentLoans;

    public Member(String memberId, String name) {
        this.memberId = memberId;
        this.name = name;
        this.currentLoans = new ArrayList<>();
    }

    public String getMemberId() { return memberId; }
    public String getName() { return name; }
    public List<Loan> getCurrentLoans() { return currentLoans; }

    public void addLoan(Loan loan) { this.currentLoans.add(loan); }
    public void removeLoan(Loan loan) { this.currentLoans.remove(loan); }

    @Override
    public String toString() {
        return String.format("Member [ID: %s, Name: %s, Active Loans Count: %d]", 
                memberId, name, currentLoans.size());
    }
}

// --- LIBRARY MANAGING CLASS ---
class Library {
    private List<Book> books;
    private List<Member> members;

    public Library() {
        this.books = new ArrayList<>();
        this.members = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void registerMember(Member member) {
        members.add(member);
    }

    // (c) Core business rule: Lend Book execution engine
    public boolean lendBook(String memberId, String isbn) {
        Book targetBook = null;
        for (Book b : books) {
            if (b.getIsbn().equals(isbn)) {
                targetBook = b;
                break;
            }
        }

        Member targetMember = null;
        for (Member m : members) {
            if (m.getMemberId().equals(memberId)) {
                targetMember = m;
                break;
            }
        }

        if (targetBook == null || targetMember == null) {
            System.out.println(">>> Error: Invalid Book ISBN or Member ID transaction rejected.");
            return false;
        }

        // Business execution constraint validation check
        if (!targetBook.isAvailable()) {
            System.out.println(">>> Transaction Rejected: '" + targetBook.getTitle() + "' is already currently on loan!");
            return false;
        }

        // Complete the link
        Loan newLoan = new Loan(targetMember, targetBook);
        targetBook.setAvailable(false);
        targetMember.addLoan(newLoan);
        System.out.println(">>> Success: '" + targetBook.getTitle() + "' successfully issued to " + targetMember.getName());
        return true;
    }

    // (c) Core business rule: Return Book execution engine
    public boolean returnBook(String isbn) {
        for (Member m : members) {
            for (Loan l : m.getCurrentLoans()) {
                if (l.getBook().getIsbn().equals(isbn)) {
                    l.getBook().setAvailable(true);
                    m.removeLoan(l);
                    System.out.println(">>> Success: '" + l.getBook().getTitle() + "' has been safely returned to the shelf.");
                    return true;
                }
            }
        }
        System.out.println(">>> Error: Return failed. No active matching records found for ISBN " + isbn);
        return false;
    }

    public void displayStatus() {
        System.out.println("\n=================================");
        System.out.println("     CURRENT LIBRARY INVENTORY   ");
        System.out.println("=================================");
        System.out.println("BOOKS:");
        for (Book b : books) System.out.println("  " + b);
        System.out.println("MEMBERS:");
        for (Member m : members) System.out.println("  " + m);
        System.out.println("=================================\n");
    }
}