import io.github.cdimascio.dotenv.Dotenv;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class SimpleJdbcReader {

    public static void main(String[] args) {

        // Läs databasuppgifterna från .env i projektets rotmapp.
        Dotenv dotenv = Dotenv.load();
        String url = dotenv.get("DB_URL");
        String user = dotenv.get("DB_USER");
        String password = dotenv.get("DB_PASSWORD");

        String sql = "SELECT book_id, title, author, published_year FROM books";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("--- BÖCKER I DATABASEN ---");

            while (rs.next()) {
                int id = rs.getInt("book_id");
                String title = rs.getString("title");
                String author = rs.getString("author");

                System.out.println("ID: " + id + " | " + title + " av " + author);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
