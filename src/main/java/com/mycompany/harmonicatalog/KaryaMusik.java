package com.mycompany.harmonicatalog;

import java.io.Serializable;
import java.time.LocalDate;

public abstract class KaryaMusik implements Serializable {
    private static final long serialVersionUID = 1L;

    private String judul;
    private String artis;
    private int tahunRilis;
    private String genre;
    private String kategori = "Umum";
    private LocalDate tanggalMasuk;
    private String catatan = "-";
    private boolean tersedia = true;

    private static int totalKaryaCount = 0;

    public KaryaMusik(String judul, String artis, int tahunRilis, String genre) throws Exception {
        setJudul(judul);
        this.artis = artis;
        setTahunRilis(tahunRilis);
        this.genre = genre;
        totalKaryaCount++;
    }

    public static int getTotalKaryaCount() {
        return totalKaryaCount;
    }

    public static void setTotalKaryaCount(int count) {
        totalKaryaCount = Math.max(0, count);
    }

    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        if (judul != null && !judul.trim().isEmpty()) {
            this.judul = judul;
        } else {
            this.judul = "Untitled Track";
        }
    }

    public String getArtis() {
        return artis;
    }

    public void setArtis(String artis) {
        this.artis = artis;
    }

    public int getTahunRilis() {
        return tahunRilis;
    }

    public void setTahunRilis(int tahunRilis) throws Exception {
        if (tahunRilis >= 1900 && tahunRilis <= 2026) {
            this.tahunRilis = tahunRilis;
        } else {
            throw new Exception("Tahun rilis tidak valid! Harus berada di antara tahun 1900 dan 2026.");
        }
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void putarPratinjau() {
        System.out.println("Memutar pratinjau sampel audio untuk: " + this.judul + " oleh " + this.artis);
    }

    public void tampilkanInfo() {
        System.out.printf("| %-22s | %-18s | %-6d | %-10s |", judul, artis, tahunRilis, genre);
    }

    public abstract void hitungEstimasiPendapatan();
    
    public String getInfoTeks() {
        return String.format("Judul: %s | Artis: %s | Tahun: %d | Genre: %s",
                getJudul(), getArtis(), getTahunRilis(), getGenre());
    }
    
    public String getKategori() {
        return (kategori == null) ? "Umum" : kategori;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    public LocalDate getTanggalMasuk() {
        return tanggalMasuk;
    }

    public void setTanggalMasuk(LocalDate tanggalMasuk) {
        this.tanggalMasuk = tanggalMasuk;
    }

    public String getCatatan() {
        return (catatan == null || catatan.isBlank()) ? "-" : catatan;
    }

    public void setCatatan(String catatan) {
        this.catatan = catatan;
    }

    public boolean isTersedia() {
        return tersedia;
    }

    public void setTersedia(boolean tersedia) {
        this.tersedia = tersedia;
    }

    public String getDetailLengkap() {
        String tgl = (tanggalMasuk != null) ? tanggalMasuk.toString() : "-";
        String status = tersedia ? "Tersedia untuk diputar" : "Arsip / Referensi";
        return getInfoTeks()
                + "\nKategori       : " + getKategori()
                + "\nTanggal Masuk  : " + tgl
                + "\nStatus         : " + status
                + "\nCatatan/Sinopsis: " + getCatatan();
    }
}