
package model;

public class Film {

    private int idFilm;
    private String judulFilm;
    private String genre;
    private int tahunRilis;
    private String status;

    public Film(int idFilm, String judulFilm,
                String genre, int tahunRilis, String status) {

        this.idFilm = idFilm;
        this.judulFilm = judulFilm;
        this.genre = genre;
        this.tahunRilis = tahunRilis;
        this.status = status;
    }

    public int getIdFilm() {
        return idFilm;
    }

    public String getJudulFilm() {
        return judulFilm;
    }

    public String getGenre() {
        return genre;
    }

    public int getTahunRilis() {
        return tahunRilis;
    }

    public String getStatus() {
        return status;
    }

    public void setJudulFilm(String judulFilm) {
        this.judulFilm = judulFilm;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setTahunRilis(int tahunRilis) {
        this.tahunRilis = tahunRilis;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}