package edu.transport;

public class MainApp {
    public static void main(String[] args) {
        // Membuat objek Mobil dan Motor
        Mobil mobil = new Mobil("Toyota Avanza", 150);
        Motor motor = new Motor("Honda Vario", 120);

        double jarak = 120; // dalam kilometer

        System.out.println("=== PERHITUNGAN WAKTU TEMPUH ===");
        System.out.println();
        System.out.println("Jarak yang ditempuh: " + jarak + " km");
        System.out.println();

        // Menghitung waktu tempuh untuk Mobil
        double waktuMobil = mobil.hitungWaktuTempuh(jarak);
        System.out.println("Mobil:");
        System.out.println("Nama              : " + mobil.getNama());
        System.out.println("Kecepatan Maks    : " + mobil.getKecepatanMaks() + " km/jam");
        System.out.println("Kecepatan Efektif : " + (mobil.getKecepatanMaks() * 0.8) + " km/jam (80%)");
        System.out.println("Waktu Tempuh      : " + String.format("%.2f", waktuMobil) + " jam");
        System.out.println();

        // Menghitung waktu tempuh untuk Motor
        double waktuMotor = motor.hitungWaktuTempuh(jarak);
        System.out.println("Motor:");
        System.out.println("Nama              : " + motor.getNama());
        System.out.println("Kecepatan Maks    : " + motor.getKecepatanMaks() + " km/jam");
        System.out.println("Kecepatan Efektif : " + (motor.getKecepatanMaks() * 0.9) + " km/jam (90%)");
        System.out.println("Waktu Tempuh      : " + String.format("%.2f", waktuMotor) + " jam");
    }
}
