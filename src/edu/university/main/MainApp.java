package edu.university.main;

import edu.university.model.Mahasiswa;

public class MainApp {
    public static void main(String[] args) {
        // Membuat minimal 3 objek Mahasiswa
        Mahasiswa[] mahasiswas = new Mahasiswa[3];

        mahasiswas[0] = new Mahasiswa("2301010001", "Budi Santoso", 3.75);
        mahasiswas[1] = new Mahasiswa("2301010002", "Siti Nurhaliza", 3.25);
        mahasiswas[2] = new Mahasiswa("2301010003", "Ahmad Fauzi", 2.80);

        // Menampilkan data mahasiswa beserta kategori IPK
        System.out.println("=== DATA MAHASISWA ===");
        System.out.println();

        for (int i = 0; i < mahasiswas.length; i++) {
            System.out.println("Mahasiswa " + (i + 1) + ":");
            System.out.println("NIM        : " + mahasiswas[i].getNim());
            System.out.println("Nama       : " + mahasiswas[i].getNama());
            System.out.println("IPK        : " + mahasiswas[i].getIpk());
            System.out.println("Kategori   : " + mahasiswas[i].getKategoriIPK());
            System.out.println();
        }
    }
}
