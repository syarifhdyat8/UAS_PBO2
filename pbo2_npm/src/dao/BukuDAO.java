package dao;

import config.DBConnection;
import model.Buku;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BukuDAO {

    public boolean simpan(Buku b) {
        String sql = "INSERT INTO buku (id_buku, judul_buku, pengarang, penerbit, tahun_terbit, stok, harga) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setString(1, b.getIdBuku());
            p.setString(2, b.getJudulBuku());
            p.setString(3, b.getPengarang());
            p.setString(4, b.getPenerbit());
            p.setInt(5, b.getTahunTerbit());
            p.setInt(6, b.getStok());
            p.setInt(7, b.getHarga());

            return p.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Simpan gagal: " + e.getMessage());
            return false;
        }
    }

    public boolean ubah(Buku b) {
        String sql = "UPDATE buku SET judul_buku=?, pengarang=?, penerbit=?, tahun_terbit=?, stok=?, harga=? " +
                     "WHERE id_buku=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setString(1, b.getJudulBuku());
            p.setString(2, b.getPengarang());
            p.setString(3, b.getPenerbit());
            p.setInt(4, b.getTahunTerbit());
            p.setInt(5, b.getStok());
            p.setInt(6, b.getHarga());
            p.setString(7, b.getIdBuku());

            return p.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Ubah gagal: " + e.getMessage());
            return false;
        }
    }

    public boolean hapus(String idBuku) {
        String sql = "DELETE FROM buku WHERE id_buku=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setString(1, idBuku);
            return p.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Hapus gagal: " + e.getMessage());
            return false;
        }
    }

    public List<Buku> tampil() {
        List<Buku> list = new ArrayList<>();
        String sql = "SELECT * FROM buku ORDER BY id_buku";
        try (Connection c = DBConnection.getConnection();
             Statement s = c.createStatement();
             ResultSet r = s.executeQuery(sql)) {

            while (r.next()) {
                Buku b = new Buku();
                b.setIdBuku(r.getString("id_buku"));
                b.setJudulBuku(r.getString("judul_buku"));
                b.setPengarang(r.getString("pengarang"));
                b.setPenerbit(r.getString("penerbit"));
                b.setTahunTerbit(r.getInt("tahun_terbit"));
                b.setStok(r.getInt("stok"));
                b.setHarga(r.getInt("harga"));
                list.add(b);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
        return list;
    }
}
