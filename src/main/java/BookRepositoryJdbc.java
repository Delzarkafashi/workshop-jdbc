import io.github.cdimascio.dotenv.Dotenv;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BookRepositoryJdbc {

    private final String url;
    private final String user;
    private final String password;

    public BookRepositoryJdbc() {
        Dotenv dotenv = Dotenv.load();
        url = dotenv.get("DB_URL");
        user = dotenv.get("DB_USER");
        password = dotenv.get("DB_PASSWORD");
    }

    public void findBooksByAuthor(String authorName) throws SQLException {
        String sql = "SELECT book_id, title, author FROM books WHERE author LIKE ?";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // Bind sökvärdet till första parametern. % matchar valfri text före och efter namnet.
            pstmt.setString(1, "%" + authorName + "%");

            try (ResultSet rs = pstmt.executeQuery()) {
                System.out.println("--- SÖKRESULTAT ---");

                while (rs.next()) {
                    int id = rs.getInt("book_id");
                    String title = rs.getString("title");
                    String author = rs.getString("author");

                    System.out.println("ID: " + id + " | " + title + " av " + author);
                }
            }
        }
    }

    public void addBook(String title, String author, String category, int year) throws SQLException {
        String sql = "INSERT INTO books (title, author, category, published_year) VALUES (?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // Parametrarna numreras från 1, i samma ordning som frågetecknen.
            pstmt.setString(1, title);
            pstmt.setString(2, author);
            pstmt.setString(3, category);
            pstmt.setInt(4, year);

            pstmt.executeUpdate();
            System.out.println("Boken har lagts till.");
        }
    }

    public int updateBookTitle(int bookId, String newTitle) throws SQLException {
        String sql = "UPDATE books SET title = ? WHERE book_id = ?";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, newTitle);
            pstmt.setInt(2, bookId);

            // executeUpdate() returnerar antalet rader som matchade uppdateringen.
            return pstmt.executeUpdate();
        }
    }
}
