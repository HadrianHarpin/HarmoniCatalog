package com.mycompany.harmonicatalog;

public class AlbumMusik extends KaryaMusik implements DapatDidownload {
    private int jumlahLagu;
    private String namaLabel;

    public AlbumMusik(String judul, String artis, int tahunRilis, String genre, int jumlahLagu, String namaLabel) throws Exception {
        super(judul, artis, tahunRilis, genre);
        setJumlahLagu(jumlahLagu);
        this.namaLabel = namaLabel;
    }

    public int getJumlahLagu() {
        return jumlahLagu;
    }

    public void setJumlahLagu(int jumlahLagu) throws Exception {
        if (jumlahLagu > 0) {
            this.jumlahLagu = jumlahLagu;
        } else {
            throw new Exception("Jumlah lagu album minimal harus 1 track!");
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
    
    @Override
    public String getInfoTeks() {
        return String.format("[Album] %s - %s (%d) | %s | %d track | Label: %s",
                getJudul(), getArtis(), getTahunRilis(), getGenre(), jumlahLagu, namaLabel);
    }
}