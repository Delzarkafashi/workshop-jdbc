import java.sql.SQLException;

public class MainApp {

    public static void main(String[] args) throws SQLException {
        BookRepositoryJdbc repo = new BookRepositoryJdbc();

        // Run i VS Code söker på standardnamnet. I terminalen kan du ange ett eget namn.
        String authorName = args.length > 0 ? args[0] : "Robert C. Martin";
        repo.findBooksByAuthor(authorName);
    }
}
