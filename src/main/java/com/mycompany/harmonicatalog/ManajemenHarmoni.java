package com.mycompany.harmonicatalog;

import java.util.ArrayList;
import java.util.HashMap;

public class ManajemenHarmoni {
    private String namaLabel;
    private StudioRekaman studioUtama; 
    private ArrayList<KaryaMusik> daftarKarya; 
    private HashMap<String, Pendengar> dataPendengar; 

    public ManajemenHarmoni(String namaLabel) {
        this.namaLabel = namaLabel;
        this.studioUtama = new StudioRekaman("Studio Rekaman Utama Harmoni", 15);
        this.daftarKarya = new ArrayList<>();
        this.dataPendengar = new HashMap<>();
    }

    public void bukaLabel() {
        System.out.println("\n[SISTEM] Menginisialisasi Label & Katalog Musik: " + namaLabel);
        studioUtama.bukaStudio();
    }

    public void tambahKarya(KaryaMusik k) {
        daftarKarya.add(k);
        System.out.println("-> Sukses: Karya musik ditambahkan ke katalog. (Total: " + daftarKarya.size() + ")");
    }

    public void tambahPendengar(Pendengar p) {
        dataPendengar.put(p.getIdPendengar(), p);
        System.out.println("-> Sukses: Data pendengar berhasil ditambahkan!");
    }

    public void lihatSemuaKarya() {
        if (daftarKarya.isEmpty()) {
            System.out.println("Katalog musik masih kosong.");
            return;
        }
        for (int i = 0; i < daftarKarya.size(); i++) {
            System.out.print((i + 1) + ". ");
            daftarKarya.get(i).tampilkanInfo();
            daftarKarya.get(i).putarPratinjau();
            daftarKarya.get(i).hitungEstimasiPendapatan();

            if (daftarKarya.get(i) instanceof DapatDidownload) {
                ((DapatDidownload) daftarKarya.get(i)).prosesDownload();
            }

            if (daftarKarya.get(i) instanceof DapatDibagikan) {
                ((DapatDibagikan) daftarKarya.get(i)).bagikanKeSosmed("WhatsApp");
            }
            System.out.println("---------------------------------------------------------------------------------------------------------");
        }
    }

    public void cariKarya(String keyword) throws KaryaMusikTidakDitemukanException {
        boolean ditemukan = false;
        System.out.println("\n---------------------------------------------------------------------------------------------------------");
        System.out.println("HASIL PENCARIAN BERDASARKAN KATA KUNCI: \"" + keyword + "\"");
        System.out.println("---------------------------------------------------------------------------------------------------------");

        for (KaryaMusik k : daftarKarya) {
            if (k.getJudul().toLowerCase().contains(keyword.toLowerCase()) || 
                k.getArtis().toLowerCase().contains(keyword.toLowerCase())) {
                k.tampilkanInfo();
                k.putarPratinjau();
                k.hitungEstimasiPendapatan();
                ditemukan = true;
            }
        }

        if (!ditemukan) {
            throw new KaryaMusikTidakDitemukanException("Gagal: Karya musik dengan kata kunci \"" + keyword + "\" tidak ditemukan.");
        }
        System.out.println("---------------------------------------------------------------------------------------------------------");
    }

    public void cariPendengar(String id) {
        if (dataPendengar.containsKey(id)) {
            System.out.println("-> Ditemukan! Nama Pendengar: " + dataPendengar.get(id).getNama());
        } else {
            System.out.println("-> Pendengar dengan ID '" + id + "' tidak terdaftar.");
        }
    }

    public void lihatSemuaPendengar() {
        System.out.println("Total Pendengar Terdaftar: " + dataPendengar.size());
        for (Pendengar p : dataPendengar.values()) {
            System.out.println("- ID: " + p.getIdPendengar() + " | Nama: " + p.getNama());
        }
    }

    public Pendengar getPendengar(String id) {
        return dataPendengar.get(id);
    }

    public KaryaMusik getKaryaInt(int index) {
        return daftarKarya.get(index);
    }

    public int getJumlahKarya() {
        return daftarKarya.size();
    }
}