import java.sql.SQLException;

public class MainApp {

    public static void main(String[] args) throws SQLException {
        BookRepositoryJdbc repo = new BookRepositoryJdbc();

        // Lägg till en ny bok med ett parametriserat INSERT.
        repo.addBook("Domain-Driven Design", "Eric Evans", "Arkitektur", 2003);

        // Sök efter författaren för att se boken som precis sparades.
        repo.findBooksByAuthor("Eric Evans");
    }
}
