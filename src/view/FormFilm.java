
package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import dao.FilmDAO;
import model.Film;
import java.util.List;

public class FormFilm extends JFrame {

    private JTextField txtJudul, txtGenre, txtTahun;
    private JComboBox<String> cmbStatus;
    private JTable tabel;
    private DefaultTableModel model;
    private FilmDAO filmDAO = new FilmDAO();

    private JButton btnTambah;
    private JLabel lblStatus;

    Color background = new Color(25, 25, 35);
    Color panelColor = new Color(38, 38, 52);
    Color purple = new Color(135, 90, 220);
    Color white = new Color(240, 240, 245);

    public FormFilm() {

        setTitle("Movie Watchlist");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel utama = new JPanel(new BorderLayout(15, 15));
        utama.setBackground(background);
        utama.setBorder(
            BorderFactory.createEmptyBorder(25, 25, 25, 25)
        );

        // HEADER
        JLabel judul = new JLabel("MOVIE WATCHLIST");
        judul.setFont(new Font("Segoe UI", Font.BOLD, 28));
        judul.setForeground(white);

        JLabel subjudul = new JLabel(
            "Manage your favorite movies"
        );
        subjudul.setForeground(Color.LIGHT_GRAY);
        subjudul.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setBackground(background);
        header.add(judul);
        header.add(subjudul);

        utama.add(header, BorderLayout.NORTH);

        // FORM
        JPanel form = new JPanel(new GridLayout(4, 2, 15, 12));
        form.setBackground(panelColor);
        form.setBorder(
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        txtJudul = new JTextField();
        txtGenre = new JTextField();
        txtTahun = new JTextField();

        cmbStatus = new JComboBox<>(
            new String[]{"Belum Ditonton", "Sudah Ditonton"}
        );

        tambahField(form, "Judul Film", txtJudul);
        tambahField(form, "Genre", txtGenre);
        tambahField(form, "Tahun Rilis", txtTahun);
        tambahField(form, "Status", cmbStatus);

        // BUTTON
        btnTambah = new JButton("Tambah Film");
        JButton btnUpdate = new JButton("Update");
        JButton btnHapus = new JButton("Hapus Film");
        JButton btnReset = new JButton("Reset");

        styleButton(btnTambah, purple);
        styleButton(btnUpdate, new Color(55, 130, 180));
        styleButton(btnHapus, new Color(190, 65, 75));
        styleButton(btnReset, new Color(75, 75, 95));

        JPanel tombol = new JPanel(new GridLayout(1, 4, 12, 0));
        tombol.setBackground(background);
        tombol.add(btnTambah);
        tombol.add(btnUpdate);
        tombol.add(btnHapus);
        tombol.add(btnReset);

        // STATUS PENYIMPANAN
        lblStatus = new JLabel(" ");
        lblStatus.setForeground(Color.YELLOW);
        lblStatus.setFont(new Font("Segoe UI", Font.BOLD, 13));

        JPanel bagianAtas = new JPanel(new BorderLayout(0, 10));
        bagianAtas.setBackground(background);
        bagianAtas.add(form, BorderLayout.CENTER);
        bagianAtas.add(tombol, BorderLayout.SOUTH);

        JPanel panelForm = new JPanel(new BorderLayout(0, 5));
        panelForm.setBackground(background);
        panelForm.add(bagianAtas, BorderLayout.CENTER);
        panelForm.add(lblStatus, BorderLayout.SOUTH);

        // TABLE
        model = new DefaultTableModel(
            new String[]{"ID", "Judul Film", "Genre", "Tahun", "Status"}, 0
        );

        tabel = new JTable(model);
        tabel.setRowHeight(32);
        tabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tabel.setBackground(panelColor);
        tabel.setForeground(white);
        tabel.setGridColor(new Color(65, 65, 80));

        tabel.getTableHeader().setBackground(purple);
        tabel.getTableHeader().setForeground(Color.WHITE);
        tabel.getTableHeader().setFont(
            new Font("Segoe UI", Font.BOLD, 13)
        );

        JScrollPane scroll = new JScrollPane(tabel);
        scroll.setBorder(
            BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(
                    new Color(70, 70, 90)
                ),
                "DAFTAR FILM",
                0, 0,
                new Font("Segoe UI", Font.BOLD, 13),
                white
            )
        );
        scroll.getViewport().setBackground(panelColor);

        JPanel tengah = new JPanel(new BorderLayout(0, 15));
        tengah.setBackground(background);
        tengah.add(panelForm, BorderLayout.NORTH);
        tengah.add(scroll, BorderLayout.CENTER);

        utama.add(tengah, BorderLayout.CENTER);

        // BUTTON ACTION
        btnTambah.addActionListener(e -> tambahFilm());
        btnUpdate.addActionListener(e -> updateFilm());
        btnHapus.addActionListener(e -> hapusFilm());
        btnReset.addActionListener(e -> resetForm());

        // MEMILIH DATA FILM
        tabel.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int baris = tabel.getSelectedRow();

                if (baris != -1) {
                    txtJudul.setText(
                        model.getValueAt(baris, 1).toString()
                    );
                    txtGenre.setText(
                        model.getValueAt(baris, 2).toString()
                    );
                    txtTahun.setText(
                        model.getValueAt(baris, 3).toString()
                    );
                    cmbStatus.setSelectedItem(
                        model.getValueAt(baris, 4).toString()
                    );
                }
            }
        });

        add(utama);

        // MENAMPILKAN DATA DARI DATABASE
        muatDataFilm();
    }

    private void tambahField(
        JPanel panel, String nama, JComponent input
    ) {
        JLabel label = new JLabel(nama);
        label.setForeground(white);
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));

        input.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        panel.add(label);
        panel.add(input);
    }

    private void styleButton(JButton button, Color warna) {
        button.setBackground(warna);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(150, 40));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    // CREATE DENGAN THREAD
    private void tambahFilm() {

        String judul = txtJudul.getText().trim();
        String genre = txtGenre.getText().trim();
        String tahun = txtTahun.getText().trim();
        String status = cmbStatus.getSelectedItem().toString();

        if (judul.isEmpty() || genre.isEmpty() || tahun.isEmpty()) {
            JOptionPane.showMessageDialog(
                this, "Semua data harus diisi!"
            );
            return;
        }

        try {
            int tahunRilis = Integer.parseInt(tahun);

            if (tahunRilis < 1888 || tahunRilis > 2100) {
                JOptionPane.showMessageDialog(
                    this, "Tahun rilis tidak valid!"
                );
                return;
            }

            Film film = new Film(
                0, judul, genre, tahunRilis, status
            );

            // MENONAKTIFKAN TOMBOL
            btnTambah.setEnabled(false);

            // MENAMPILKAN STATUS
            lblStatus.setText("Menyimpan...");

            // PROSES DATABASE DI THREAD
            new Thread(() -> {

                boolean berhasil = filmDAO.tambahFilm(film);

                List<Film> daftarFilm = filmDAO.tampilFilm();

                // MEMPERBARUI GUI
                SwingUtilities.invokeLater(() -> {

                    btnTambah.setEnabled(true);
                    lblStatus.setText(" ");

                    if (berhasil) {
                        JOptionPane.showMessageDialog(
                            this, "Film berhasil ditambahkan!"
                        );

                        resetForm();

                        model.setRowCount(0);

                        for (Film data : daftarFilm) {
                            model.addRow(new Object[]{
                                data.getIdFilm(),
                                data.getJudulFilm(),
                                data.getGenre(),
                                data.getTahunRilis(),
                                data.getStatus()
                            });
                        }

                    } else {
                        JOptionPane.showMessageDialog(
                            this, "Film gagal ditambahkan!"
                        );
                    }
                });

            }).start();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                this, "Tahun harus berupa angka!"
            );
        }
    }

    // READ
    private void muatDataFilm() {

        model.setRowCount(0);

        List<Film> daftarFilm = filmDAO.tampilFilm();

        for (Film film : daftarFilm) {
            model.addRow(new Object[]{
                film.getIdFilm(),
                film.getJudulFilm(),
                film.getGenre(),
                film.getTahunRilis(),
                film.getStatus()
            });
        }
    }

    // UPDATE
    private void updateFilm() {

        int baris = tabel.getSelectedRow();

        if (baris == -1) {
            JOptionPane.showMessageDialog(
                this, "Pilih film yang ingin diubah!"
            );
            return;
        }

        String judul = txtJudul.getText().trim();
        String genre = txtGenre.getText().trim();
        String tahun = txtTahun.getText().trim();
        String status = cmbStatus.getSelectedItem().toString();

        if (judul.isEmpty() || genre.isEmpty() || tahun.isEmpty()) {
            JOptionPane.showMessageDialog(
                this, "Semua data harus diisi!"
            );
            return;
        }

        try {
            int idFilm = Integer.parseInt(
                model.getValueAt(baris, 0).toString()
            );

            int tahunRilis = Integer.parseInt(tahun);

            if (tahunRilis < 1888 || tahunRilis > 2100) {
                JOptionPane.showMessageDialog(
                    this, "Tahun rilis tidak valid!"
                );
                return;
            }

            Film film = new Film(
                idFilm, judul, genre, tahunRilis, status
            );

            boolean berhasil = filmDAO.updateFilm(film);

            if (berhasil) {
                JOptionPane.showMessageDialog(
                    this, "Film berhasil diperbarui!"
                );
                resetForm();
                muatDataFilm();
            } else {
                JOptionPane.showMessageDialog(
                    this, "Film gagal diperbarui!"
                );
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                this, "Tahun harus berupa angka!"
            );
        }
    }

    // DELETE
    private void hapusFilm() {

        int baris = tabel.getSelectedRow();

        if (baris == -1) {
            JOptionPane.showMessageDialog(
                this, "Pilih film yang ingin dihapus!"
            );
            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(
            this,
            "Apakah Anda yakin ingin menghapus film ini?",
            "Konfirmasi Hapus",
            JOptionPane.YES_NO_OPTION
        );

        if (konfirmasi == JOptionPane.YES_OPTION) {

            int idFilm = Integer.parseInt(
                model.getValueAt(baris, 0).toString()
            );

            boolean berhasil = filmDAO.hapusFilm(idFilm);

            if (berhasil) {
                JOptionPane.showMessageDialog(
                    this, "Film berhasil dihapus!"
                );

                resetForm();
                muatDataFilm();

            } else {
                JOptionPane.showMessageDialog(
                    this, "Film gagal dihapus!"
                );
            }
        }
    }

    // RESET
    private void resetForm() {
        txtJudul.setText("");
        txtGenre.setText("");
        txtTahun.setText("");
        cmbStatus.setSelectedIndex(0);
        tabel.clearSelection();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new FormFilm().setVisible(true);
        });
    }
}