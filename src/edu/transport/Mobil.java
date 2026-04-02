package edu.transport;

public class Mobil extends Kendaraan {

    public Mobil() {
    }

    public Mobil(String nama, double kecepatanMaks) {
        super(nama, kecepatanMaks);
    }

    @Override
    public double hitungWaktuTempuh(double jarak) {
        // Kecepatan efektif = 80% dari kecepatan maksimum
        double kecepatanEfektif = getKecepatanMaks() * 0.8;
        // Rumus waktu tempuh = jarak / kecepatan efektif
        return jarak / kecepatanEfektif;
    }
}
