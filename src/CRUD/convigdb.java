/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CRUD;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author LENOVO
 */
public class convigdb {

    public Connection koneksi;

    // Constructor: otomatis menjalankan getKoneksi() saat new convigdb() dipanggil
    public convigdb() {
        this.koneksi = getKoneksi();
    }

    // Method koneksi ke MySQL Laragon
    public final Connection getKoneksi() {
        try {
            String url = "jdbc:mysql://localhost:3306/layanan_masyarakat";
            String user = "root";
            String password = ""; // Default Laragon tanpa password

            // Menggunakan Driver MySQL Connector terbaru
            Class.forName("com.mysql.cj.jdbc.Driver");

            koneksi = DriverManager.getConnection(url, user, password);
            System.out.println("Koneksi berhasil ke MySQL Laragon!");
        } catch (ClassNotFoundException e) {
            System.out.println("Driver JDBC tidak ditemukan: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Koneksi gagal: " + e.getMessage());
        }
        return koneksi;
    }

    // ================= CRUD WISATA =================
    public void simpanWisata(String kd, String ws, String lk, String hrg, String jam) {
        try {
            String sqlsimpan = "INSERT INTO wisata (wisataID, namaWisata, lokasi, hargaTiket, jamOperasional) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement perintah = this.koneksi.prepareStatement(sqlsimpan);
            perintah.setString(1, kd);
            perintah.setString(2, ws);
            perintah.setString(3, lk);
            perintah.setString(4, hrg);
            perintah.setString(5, jam);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Wisata berhasil disimpan!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal simpan Wisata: " + e.getMessage());
        }
    }

    public void ubahWisata(String kd, String ws, String lk, String hrg, String jam) {
        try {
            String sqlubah = "UPDATE wisata SET namaWisata = ?, lokasi = ?, hargaTiket = ?, jamOperasional = ? WHERE wisataID = ?";
            PreparedStatement perintah = this.koneksi.prepareStatement(sqlubah);
            perintah.setString(1, ws);
            perintah.setString(2, lk);
            perintah.setString(3, hrg); // masuk ke hargaTiket
            perintah.setString(4, jam); // masuk ke jamOperasional
            perintah.setString(5, kd); // masuk ke wisataID
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Wisata berhasil diubah!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal ubah Wisata: " + e.getMessage());
        }
    }

    public void hapusWisata(String kd) {
        try {
            String sqlhapus = "DELETE FROM wisata WHERE wisataID = ?";
            PreparedStatement perintah = this.koneksi.prepareStatement(sqlhapus);
            perintah.setString(1, kd);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Wisata berhasil dihapus!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal hapus Wisata: " + e.getMessage());
        }
    }
    

    
    // ================= CRUD UMKM =================
    public void simpanUMKM(String kd, String um, String jn, String lk, String kn) {
        try {
            String sqlsimpan = "INSERT INTO umkm (umkmID, namaUMKM, jenisProduk, lokasi, kontak) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement perintah = this.koneksi.prepareStatement(sqlsimpan);
            perintah.setString(1, kd);
            perintah.setString(2, um);
            perintah.setString(3, jn);
            perintah.setString(4, lk);
            perintah.setString(5, kn);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data UMKM berhasil disimpan!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal simpan UMKM: " + e.getMessage());
        }
    }

    public void ubahUMKM(String kd, String um, String jn, String lk, String kn) {
        try {
            String sqlubah = "UPDATE umkm SET namaUMKM = ?, jenisProduk = ?, lokasi = ?, kontak = ? WHERE umkmID = ?";
            PreparedStatement perintah = this.koneksi.prepareStatement(sqlubah);
            perintah.setString(1, um);
            perintah.setString(2, jn);
            perintah.setString(3, lk);
            perintah.setString(4, kn);
            perintah.setString(5, kd);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data UMKM berhasil diubah!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal ubah UMKM: " + e.getMessage());
        }
    }

    public void hapusUMKM(String kd) {
        try {
            String sqlhapus = "DELETE FROM umkm WHERE umkmID = ?";
            PreparedStatement perintah = this.koneksi.prepareStatement(sqlhapus);
            perintah.setString(1, kd);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data UMKM berhasil dihapus!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal hapus UMKM: " + e.getMessage());
        }
    }
}