package com.dudung;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class HotelService {

    public HotelService() { }

    // 1. CARI KAMAR (Pake Logika Filter SQL)
    public List<Kamar> getAvailableRooms(LocalDate checkIn, int duration) {
        List<Kamar> listKamar = new ArrayList<>();
        LocalDate checkOut = checkIn.plusDays(duration);

        // Intinya: Ambil kamar yg NOMORNYA GAK ADA di daftar booking tanggal segitu
        String sql = "SELECT * FROM kamar WHERE nomor_kamar NOT IN (" +
                     "   SELECT nomor_kamar FROM reservasi " +
                     "   WHERE check_in < ? AND (check_in + (durasi * interval '1 day')) > ?" +
                     ") ORDER BY nomor_kamar ASC";

        try (Connection conn = DB.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setDate(1, java.sql.Date.valueOf(checkOut));
            pstmt.setDate(2, java.sql.Date.valueOf(checkIn));

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                // Ambil data (Tipe & Kasur udah String, jadi simpel)
                listKamar.add(new Kamar(
                    rs.getString("nomor_kamar"),
                    rs.getString("tipe_kamar"), 
                    rs.getString("tipe_kasur")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return listKamar;
    }

    // 2. BOOKING KAMAR (Simpan ke DB)
    public Reservasi bookRoom(String guestName, Kamar kamar, LocalDate checkIn, int duration) {
        String sql = "INSERT INTO reservasi (nama_tamu, nomor_kamar, check_in, durasi) VALUES (?, ?, ?, ?)";

        try (Connection conn = DB.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, guestName);
            pstmt.setString(2, kamar.getNomorKamar());
            pstmt.setDate(3, java.sql.Date.valueOf(checkIn));
            pstmt.setInt(4, duration);

            pstmt.executeUpdate(); // EKSEKUSI SIMPAN
            
            // Balikin struk
            return new Reservasi(guestName, kamar, checkIn, duration);

        } catch (SQLException e) {
            System.out.println("Gagal Booking: " + e.getMessage());
            return null;
        }
    }

    // 3. LIHAT SEMUA KAMAR (Admin)
    public List<Kamar> getAllRooms() {
        List<Kamar> listKamar = new ArrayList<>();
        String sql = "SELECT * FROM kamar ORDER BY nomor_kamar ASC";

        try (Connection conn = DB.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                listKamar.add(new Kamar(
                    rs.getString("nomor_kamar"),
                    rs.getString("tipe_kamar"),
                    rs.getString("tipe_kasur")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return listKamar;
    }
}