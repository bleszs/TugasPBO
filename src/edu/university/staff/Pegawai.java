package edu.university.staff;

public class Pegawai {
    private String nama;
    private double gajiPokok;

    public Pegawai() {
    }

    public Pegawai(String nama, double gajiPokok) {
        this.nama = nama;
        this.gajiPokok = gajiPokok;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public double getGajiPokok() {
        return gajiPokok;
    }

    public void setGajiPokok(double gajiPokok) {
        this.gajiPokok = gajiPokok;
    }

    // Method hitungGaji yang secara default mengembalikan gaji pokok
    public double hitungGaji() {
        return gajiPokok;
    }
}
