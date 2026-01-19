package com.dudung;

public class Kamar {
    private String nomorKamar;
    private String tipeKamar;
    private String tipeKasur;
    // private TipeKamar tipeKamar;
    // private TipeKasur tipeKasur;
    private boolean Kosong;

    // Constructor
    public Kamar(String nomorKamar, String tipeKamar, String tipeKasur) {
        this.nomorKamar = nomorKamar;
        this.tipeKamar = tipeKamar;
        this.tipeKasur = tipeKasur;
        this.Kosong = true; 
    }

    // GET-SET

    public String getNomorKamar() {
        return nomorKamar;
    }

    public String getTipeKamar() {
        return tipeKamar;
    }

    public String getTipeKasur() {
        return tipeKasur;
    }

    public boolean isKosong() {
        return Kosong;
    }

    public void setKosong(boolean kosong) {
        this.Kosong = kosong;
    }

    @Override
    public String toString() {
        return "Kamar " + nomorKamar + " [" + tipeKamar + " - " + tipeKasur + "]";
    }
}