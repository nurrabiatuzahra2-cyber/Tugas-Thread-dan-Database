
package dao;

import config.Database;
import model.Film;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FilmDAO {

    // CREATE
    public boolean tambahFilm(Film film) {
        String sql = "INSERT INTO film "
                + "(judul_film, genre, tahun_rilis, status) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection conn = Database.getConnection()) {
            conn.setAutoCommit(false);

            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, film.getJudulFilm());
                ps.setString(2, film.getGenre());
                ps.setInt(3, film.getTahunRilis());
                ps.setString(4, film.getStatus());

                int hasil = ps.executeUpdate();
                conn.commit();
                return hasil > 0;
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // READ
    public List<Film> tampilFilm() {
        List<Film> daftarFilm = new ArrayList<>();
        String sql = "SELECT * FROM film";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Film film = new Film(
                    rs.getInt("id_film"),
                    rs.getString("judul_film"),
                    rs.getString("genre"),
                    rs.getInt("tahun_rilis"),
                    rs.getString("status")
                );

                daftarFilm.add(film);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return daftarFilm;
    }

    // UPDATE
    public boolean updateFilm(Film film) {
        String sql = "UPDATE film SET judul_film=?, "
                + "genre=?, tahun_rilis=?, status=? "
                + "WHERE id_film=?";

        try (Connection conn = Database.getConnection()) {
            conn.setAutoCommit(false);

            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, film.getJudulFilm());
                ps.setString(2, film.getGenre());
                ps.setInt(3, film.getTahunRilis());
                ps.setString(4, film.getStatus());
                ps.setInt(5, film.getIdFilm());

                int hasil = ps.executeUpdate();
                conn.commit();
                return hasil > 0;
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // DELETE
    public boolean hapusFilm(int idFilm) {
        String sql = "DELETE FROM film WHERE id_film=?";

        try (Connection conn = Database.getConnection()) {
            conn.setAutoCommit(false);

            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, idFilm);

                int hasil = ps.executeUpdate();
                conn.commit();
                return hasil > 0;
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}