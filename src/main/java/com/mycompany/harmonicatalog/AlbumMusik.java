package com.mycompany.harmonicatalog;

public class AlbumMusik extends KaryaMusik implements DapatDidownload {
    private int jumlahLagu;
    private String namaLabel;

    public AlbumMusik(String judul, String artis, int tahunRilis, String genre, int jumlahLagu, String namaLabel) {
        super(judul, artis, tahunRilis, genre);
        setJumlahLagu(jumlahLagu);
        this.namaLabel = namaLabel;
    }

    public int getJumlahLagu() {
        return jumlahLagu;
    }

    public void setJumlahLagu(int jumlahLagu) {
        if (jumlahLagu > 0) {
            this.jumlahLagu = jumlahLagu;
        } else {
            System.out.println("[Peringatan] Jumlah lagu album minimal 1! Set ke default (1).");
            this.jumlahLagu = 1;
        }
    }

    public String getNamaLabel() {
        return namaLabel;
    }

    public void setNamaLabel(String namaLabel) {
        this.namaLabel = namaLabel;
    }

    @Override
    public void putarPratinjau() {
        System.out.println(" -> [ALBUM SAMPLER] Memutar medley album '" + getJudul() + "' (" + jumlahLagu + " track) Rilisan " + namaLabel);
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.printf(" Tipe: ALBUM  (%d tracks) | Label: %-15s |%n", jumlahLagu, namaLabel);
    }

    @Override
    public void hitungEstimasiPendapatan() {
        System.out.println(" -> [Info Royalti] Pendapatan Album dihitung dari penjualan fisik/digital album utuh + royalti label.");
    }

    @Override
    public void prosesDownload() {
        System.out.println(" -> [Download] Album '" + getJudul() + "' lengkap dengan " + jumlahLagu + " track berhasil diunduh.");
    }
}