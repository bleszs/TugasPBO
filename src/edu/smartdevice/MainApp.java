package edu.smartdevice;

public class MainApp {
    public static void main(String[] args) {
        System.out.println("=== SMART WATCH DEMO ===");
        System.out.println();

        // Membuat objek SmartWatch
        SmartWatch smartWatch = new SmartWatch();

        System.out.println("Status awal:");
        System.out.println("Baterai  : " + smartWatch.getBatteryLevel() + "%");
        System.out.println("Koneksi  : " + (smartWatch.isConnected() ? "Terhubung" : "Tidak Terhubung"));
        System.out.println();

        // Mengisi baterai
        System.out.println("--- Mengisi Baterai ---");
        smartWatch.chargeBattery(50);
        System.out.println();

        // Mencoba koneksi wifi
        System.out.println("--- Mencoba Koneksi WiFi ---");
        smartWatch.connectWifi("MyHomeWiFi");
        System.out.println();

        // Menampilkan status baterai dan koneksi
        System.out.println("--- Status Akhir ---");
        System.out.println("Baterai  : " + smartWatch.getBatteryLevel() + "%");
        System.out.println("Koneksi  : " + (smartWatch.isConnected() ? "Terhubung" : "Tidak Terhubung"));
        if (smartWatch.isConnected()) {
            System.out.println("SSID     : " + smartWatch.getSsid());
        }
    }
}
