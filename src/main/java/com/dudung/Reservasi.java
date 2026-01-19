package com.dudung;

import java.time.LocalDate;


public class Reservasi {
    private String Nama;
    private Kamar kamar;
    private LocalDate checkInDate;
    private int durationDays;
    private double totalPrice;

    public Reservasi(String nama, Kamar kamar, LocalDate checkInDate, int durationDays) {
        this.Nama = nama;
        this.kamar = kamar;
        this.checkInDate = checkInDate;
        this.durationDays = durationDays;
        
        // LOGIKA HITUNG 
        this.totalPrice = hitungHarga(); 
    }

        private double hitungHarga() {
            double hargaPermalam = 0;
            
            switch (kamar.getTipeKamar()) {
                case "Standart":
                    hargaPermalam = 500000;
                    break;
                case "DELUXE":
                    hargaPermalam = 750000;
                    break;
                case "LUXURY":
                    hargaPermalam = 1000000;
                    break;
                default:
                    hargaPermalam = 500000;
                    break;
            }return hargaPermalam * durationDays;
        }


                // this.totalPrice = calculatePrice(); 
                // private double calculatePrice() {
                    //     // Harga tipe kamar * durasi
    //     return kamar.getTipeKamar().getBasePrice() * durationDays;
    // }
    public Kamar getKamar() {
         return kamar; 
        }

    public LocalDate getCheckInDate() { 
        return checkInDate; 
    }

    public int getDurationDays() { 
        return durationDays; 
    }

  
    public void printInvoice() {
        System.out.println("=== BUKTI RESERVASI ===");
        System.out.println("Tamu: " + Nama);
        System.out.println("Kamar: " + kamar.getNomorKamar() + " (" + kamar.getNomorKamar() + ")");
        System.out.println("Check-in: " + checkInDate);
        System.out.println("Durasi: " + durationDays + " malam");
        System.out.println("Total Bayar: Rp " + totalPrice);
        System.out.println("=======================");
    }

    
}
