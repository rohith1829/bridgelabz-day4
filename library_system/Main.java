package library_system;

public class Main {
    public static void main(String[] args) {
        Book b1 = new Fiction("The Alchemist", "Paulo Coelho");
        Book b2 = new NonFiction("Sapiens", "Yuval Noah Harari");
        Book b3 = new Magazine("Time Magazine", "Various Authors");

        b1.printDetails();
        b1.issueBook();
        b1.issueBook(); // Try issuing again
        b1.returnBook();

        System.out.println();

        b2.printDetails();
        b2.issueBook();
        b2.returnBook();

        System.out.println();

        b3.printDetails();
        b3.issueBook();
    }
}

