import java.sql.SQLException;
import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) throws SQLException {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Bokens ID: ");
            int bookId;

            try {
                bookId = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("ID måste vara ett heltal.");
                return;
            }

            if (bookId <= 0) {
                System.out.println("ID måste vara ett positivt heltal.");
                return;
            }

            System.out.print("Ny titel: ");
            String newTitle = scanner.nextLine().trim();
            if (newTitle.isBlank()) {
                System.out.println("Titeln får inte vara tom.");
                return;
            }

            BookRepositoryJdbc repo = new BookRepositoryJdbc();
            int updatedRows = repo.updateBookTitle(bookId, newTitle);

            if (updatedRows > 0) {
                System.out.println("Titeln har uppdaterats till: " + newTitle);
            } else {
                System.out.println("Ingen bok hittades med ID: " + bookId);
            }
        }
    }
}
