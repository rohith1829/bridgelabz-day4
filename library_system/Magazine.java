package library_system;

public class Magazine extends Book {
    public Magazine(String title, String author) {
        super(title, author);
    }

    @Override
    public void printDetails() {
        System.out.println("Magazine: " + getTitle() + " by " + getAuthor());
    }
}
