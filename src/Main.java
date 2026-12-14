
import config.Database;
import java.sql.Connection;

public class Main {

    public static void main(String[] args) {

        Connection conn = Database.getConnection();

        if (conn != null) {
            System.out.println("Movie Watchlist siap digunakan!");

            try {
                conn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }

        } else {
            System.out.println("Gagal menghubungkan database.");
        }
    }
}