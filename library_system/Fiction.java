package library_system;

public class Fiction extends Book {
    public Fiction(String title, String author) {
        super(title, author);
    }

    @Override
    public void printDetails() {
        System.out.println("Fiction Book: " + getTitle() + " by " + getAuthor());
    }
}
