package edu.transport;

public class Motor extends Kendaraan {

    public Motor() {
    }

    public Motor(String nama, double kecepatanMaks) {
        super(nama, kecepatanMaks);
    }

    @Override
    public double hitungWaktuTempuh(double jarak) {
        // Kecepatan efektif = 90% dari kecepatan maksimum
        double kecepatanEfektif = getKecepatanMaks() * 0.9;
        // Rumus waktu tempuh = jarak / kecepatan efektif
        return jarak / kecepatanEfektif;
    }
}
