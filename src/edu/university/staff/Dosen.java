package edu.university.staff;

public class Dosen extends Pegawai {
    private int jumlahSKS;

    public Dosen() {
    }

    public Dosen(String nama, double gajiPokok, int jumlahSKS) {
        super(nama, gajiPokok);
        this.jumlahSKS = jumlahSKS;
    }

    public int getJumlahSKS() {
        return jumlahSKS;
    }

    public void setJumlahSKS(int jumlahSKS) {
        this.jumlahSKS = jumlahSKS;
    }

    @Override
    public double hitungGaji() {
        // gaji = gajiPokok + (jumlahSKS * 150000)
        return getGajiPokok() + (jumlahSKS * 150000);
    }
}
