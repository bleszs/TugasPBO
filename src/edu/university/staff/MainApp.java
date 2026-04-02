package edu.university.staff;

public class MainApp {
    public static void main(String[] args) {
        // Membuat array bertipe Pegawai yang berisi beberapa objek Dosen dan Staf Administrasi
        Pegawai[] pegawais = new Pegawai[4];

        pegawais[0] = new Dosen("Dr. Budi Hartono", 5000000, 12);
        pegawais[1] = new Dosen("Prof. Siti Aminah", 6000000, 16);
        pegawais[2] = new StafAdministrasi("Ahmad Wijaya", 3000000, 10);
        pegawais[3] = new StafAdministrasi("Rina Kusuma", 3500000, 8);

        // Menampilkan semua data yang ada di dalam array
        System.out.println("=== DATA PEGAWAI ===");
        System.out.println();

        for (int i = 0; i < pegawais.length; i++) {
            System.out.println("Pegawai " + (i + 1) + ":");
            System.out.println("Nama       : " + pegawais[i].getNama());
            System.out.println("Gaji Pokok : Rp " + String.format("%,.0f", pegawais[i].getGajiPokok()));

            if (pegawais[i] instanceof Dosen) {
                Dosen dosen = (Dosen) pegawais[i];
                System.out.println("Jumlah SKS : " + dosen.getJumlahSKS());
                System.out.println("Jabatan    : Dosen");
            } else if (pegawais[i] instanceof StafAdministrasi) {
                StafAdministrasi staf = (StafAdministrasi) pegawais[i];
                System.out.println("Jam Lembur : " + staf.getJamLembur());
                System.out.println("Jabatan    : Staf Administrasi");
            }

            System.out.println("Total Gaji : Rp " + String.format("%,.0f", pegawais[i].hitungGaji()));
            System.out.println();
        }
    }
}
