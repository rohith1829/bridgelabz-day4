package library_system;

public class NonFiction extends Book {
    public NonFiction(String title, String author) {
        super(title, author);
    }

    @Override
    public void printDetails() {
        System.out.println("Non-Fiction Book: " + getTitle() + " by " + getAuthor());
    }
}
