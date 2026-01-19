package com.dudung;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.util.List;

public class MainApp extends Application {
    
    private HotelService service = new HotelService();
    private Stage window;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        window = primaryStage;
        window.setTitle("Reservasi Hotel Dudung");
    
        showMainMenu();

        window.show();
    }

    private void showMainMenu() {
        Label lblJudul = new Label ("Selamat Datang Di Hotel Dudung");
        lblJudul.getStyleClass().add("label-judul");

        Button btnTamu = new Button("Mode Tamu");
        Button btnAdmin = new Button("Mode Resepsionis");
        Button btnExit = new Button("Keluar");

        //Stryling CSS
        btnTamu.getStyleClass().add("button-menu");
        btnAdmin.getStyleClass().add("button-menu");
        btnExit.getStyleClass().add("button-danger");

        btnTamu.setMinWidth(250);
        btnAdmin.setMinWidth(250);
        btnExit.setMinWidth(250);

        // Aksi Tombol
        btnTamu.setOnAction(e -> showGuestInputDate());
        btnAdmin.setOnAction(e -> showAdminMenu());
        btnExit.setOnAction(e -> window.close());

        VBox layout = new VBox(15);
        layout.setAlignment(Pos.CENTER);
        layout.getChildren().addAll(lblJudul, btnTamu, btnAdmin, btnExit);

        setScene(layout);
    }
    
    // ==========================================
    // FLOW TAMU: STEP 1 (INPUT TANGGAL)
    // ==========================================
    private void showGuestInputDate() {
        Label lblInstruksi = new Label("Mau menginap tanggal berapa?");
        lblInstruksi.getStyleClass().add("label-subjudul");

        // Input Tanggal Check-in
        DatePicker datePicker = new DatePicker(LocalDate.now());
        
        // Input Durasi
        TextField txtDurasi = new TextField();
        txtDurasi.setPromptText("Berapa malam? (Contoh: 2)");
        txtDurasi.setMaxWidth(200);

        Button btnCari = new Button("Cari Kamar Tersedia");
        Button btnKembali = new Button("Kembali");

        btnCari.getStyleClass().add("button-action");
        btnKembali.getStyleClass().add("button-danger");

        // Logika Cari Kamar
        btnCari.setOnAction(e -> {
            try {
                LocalDate checkIn = datePicker.getValue();
                int durasi = Integer.parseInt(txtDurasi.getText());
                
                // Panggil Service buat nyari kamar
                List<Kamar> availableRooms = service.getAvailableRooms(checkIn, durasi);
                
                // Lanjut ke Step 2: Pilih Kamar
                showGuestRoomSelection(availableRooms, checkIn, durasi);

            } catch (NumberFormatException ex) {
                showAlert("Error", "Durasi harus angka!", null);
            } catch (Exception ex) {
                showAlert("Error", "Data tidak valid!", null);
            }
        });

        btnKembali.setOnAction(e -> showMainMenu());

        VBox layout = new VBox(15);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(20));
        layout.getChildren().addAll(lblInstruksi, new Label("Check-in:"), datePicker, new Label("Durasi (Malam):"), txtDurasi, btnCari, btnKembali);

        setScene(layout);
    }

    // ==========================================
    // FLOW TAMU: STEP 2 (PILIH KAMAR)
    // ==========================================
    private void showGuestRoomSelection(List<Kamar> availableRooms, LocalDate checkIn, int durasi) {
        VBox layoutList = new VBox(10); // Wadah untuk daftar kamar
        layoutList.setPadding(new Insets(10));
        
        Label lblJudul = new Label("Pilih Kamar Tersedia:");
        lblJudul.getStyleClass().add("label-subjudul");
        layoutList.getChildren().add(lblJudul);

        if (availableRooms.isEmpty()) {// Ngecek kamar kosong
            layoutList.getChildren().add(new Label("Yah, penuh semua di tanggal segitu :("));
        } else {
            // Looping untuk bikin kartu tiap kamar
            for (Kamar k : availableRooms) {
                HBox card = new HBox(15);
                card.getStyleClass().add("card-kamar"); // CSS Kotak Putih
                card.setAlignment(Pos.CENTER_LEFT);

                // Info Kamar
                String info = "Kamar " + k.getNomorKamar() + "\n" +
                              k.getTipeKamar() + " - " + k.getTipeKasur();
                Label lblInfo = new Label(info);
                
                // Tombol Pilih
                Button btnPilih = new Button("Pilih");
                btnPilih.getStyleClass().add("button-action");
                
                // Pas diklik, lanjut ke Step 3: Input Nama
                btnPilih.setOnAction(e -> showGuestInputName(k, checkIn, durasi));

                card.getChildren().addAll(lblInfo, btnPilih);
                layoutList.getChildren().add(card);
            }
        }

        Button btnBatal = new Button("Batal / Cari Ulang");
        btnBatal.getStyleClass().add("button-danger");
        btnBatal.setOnAction(e -> showGuestInputDate());

        // Bungkus pake ScrollPane biar bisa discroll kalau kamarnya banyak
        VBox rootLayout = new VBox(15);
        rootLayout.setPadding(new Insets(20));
        ScrollPane scrollPane = new ScrollPane(layoutList);
        scrollPane.setFitToWidth(true); // Biar lebar ngikutin layar

        rootLayout.getChildren().addAll(lblJudul, scrollPane, btnBatal);
        setScene(rootLayout);
    }

    // ==========================================
    // FLOW TAMU: STEP 3 (INPUT NAMA & KONFIRMASI)
    // ==========================================
    private void showGuestInputName(Kamar kamarDipilih, LocalDate checkIn, int durasi) {
        Label lblJudul = new Label("Selesaikan Pemesanan");
        lblJudul.getStyleClass().add("label-subjudul");

        Label lblDetail = new Label("Anda memilih Kamar " + kamarDipilih.getNomorKamar() + 
                                    " (" + kamarDipilih.getTipeKamar() + ")\n" +
                                    "Untuk tanggal: " + checkIn);

        TextField txtNama = new TextField();
        txtNama.setPromptText("Masukkan Nama Lengkap Anda");
        txtNama.setMaxWidth(300);

        Button btnKonfirmasi = new Button("KONFIRMASI BOOKING");
        btnKonfirmasi.getStyleClass().add("button-action");

        btnKonfirmasi.setOnAction(e -> {
            if (txtNama.getText().isEmpty()) {
                showAlert("Warning", "Nama harus diisi!", null);
                return;
            }

            // PANGGIL SERVICE DAN TAMPUNG HASILNYA
            Reservasi hasil = service.bookRoom(txtNama.getText(), kamarDipilih, checkIn, durasi);
            
            // CEK HASILNYA
            if (hasil != null) {
                // Kalau TIDAK null, berarti SUKSES
                showAlert("Sukses", "Booking Berhasil!\nTerima kasih " + txtNama.getText(), () -> showMainMenu());
            } else {
                // Kalau NULL, berarti GAGAL (Cek Terminal buat liat errornya)
                showAlert("Error", "Gagal menyimpan ke Database!\nCek Terminal VS Code untuk detail error.", null);
            }
        });

        Button btnBatal = new Button("Batal");
        btnBatal.getStyleClass().add("button-danger");
        btnBatal.setOnAction(e -> showGuestInputDate());

        VBox layout = new VBox(15);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(20));
        layout.getChildren().addAll(lblJudul, lblDetail, new Label("Nama Pemesan:"), txtNama, btnKonfirmasi, btnBatal);

        setScene(layout);
    }

    // ==========================================
    // HALAMAN ADMIN (RESEPSIONIS)
    // ==========================================
    private void showAdminMenu() {
        VBox layoutList = new VBox(10);
        
        Label lblJudul = new Label("Status Semua Kamar (Admin View)");
        lblJudul.getStyleClass().add("label-subjudul");
        layoutList.getChildren().add(lblJudul);

        // Ambil SEMUA kamar (mau kosong atau isi)
        List<Kamar> allRooms = service.getAllRooms();

        for (Kamar k : allRooms) {
            HBox card = new HBox(10);
            card.getStyleClass().add("card-kamar");
            // Default, nanti kita update logic isBooked kalo pake DB
            
            Label lbl = new Label(k.toString());
            card.getChildren().add(lbl);
            layoutList.getChildren().add(card);
        }

        Button btnBack = new Button("Kembali ke Menu Utama");
        btnBack.getStyleClass().add("button-danger");
        btnBack.setOnAction(e -> showMainMenu());

        VBox root = new VBox(15);
        root.setPadding(new Insets(20));
        ScrollPane scroll = new ScrollPane(layoutList);
        
        root.getChildren().addAll(lblJudul, scroll, btnBack);
        setScene(root);
    }

    // ==========================================
    // HELPER METHODS (Biar gak ngulang kodingan)
    // ==========================================
    
    // Method ganti Scene + Pasang CSS otomatis
    private void setScene(Parent layout) {
        Scene scene = new Scene(layout, 600, 500); // Ukuran window default
        
        // PENTING: Pasang CSS
        try {
            scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());
        } catch (Exception e) {
            System.out.println("CSS Gak ketemu! Pastikan file ada di src/main/resources/style.css");
        }
        
        window.setScene(scene);
    }

    // Method bikin Popup Alert sederhana
    private void showAlert(String title, String content, Runnable onOk) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
        
        if (onOk != null) {
            onOk.run();
        }
    }
}
