package com.mycompany.harmonicatalog;

import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class ManajemenHarmoni {
    private static final String DATA_FILE = "data_harmoni.dat";
    private static final String LOG_FILE = "log_streaming.txt";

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
            if (k.getJudul().toLowerCase().contains(keyword.toLowerCase())
                    || k.getArtis().toLowerCase().contains(keyword.toLowerCase())) {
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

    public void simpanDataKeFile() {
        ObjectOutputStream mesinPembeku = null;
        try {
            FileOutputStream fileKeluar = new FileOutputStream(DATA_FILE);
            mesinPembeku = new ObjectOutputStream(fileKeluar);
            mesinPembeku.writeObject(this.daftarKarya);
            mesinPembeku.writeObject(this.dataPendengar);
            System.out.println("-> [SERIALIZATION] Data katalog (" + daftarKarya.size() + " karya) & pendengar ("
                    + dataPendengar.size() + " user) berhasil disimpan ke '" + DATA_FILE + "'.");
        } catch (Exception e) {
            System.out.println("-> [ERROR SERIALIZATION] Gagal menyimpan data: " + e.getMessage());
        } finally {
            if (mesinPembeku != null) {
                try {
                    mesinPembeku.close();
                } catch (Exception e) {
                    System.out.println("-> [ERROR SERIALIZATION] Gagal menutup stream: " + e.getMessage());
                }
            }
        }
    }

    @SuppressWarnings("unchecked")
    public boolean muatDataDariFile() {
        File cekFile = new File(DATA_FILE);
        if (!cekFile.exists()) {
            System.out.println("-> [DESERIALIZATION] File '" + DATA_FILE + "' belum ditemukan. Menggunakan data awal.");
            return false;
        }

        ObjectInputStream mesinPembangkit = null;
        try {
            FileInputStream fileMasuk = new FileInputStream(cekFile);
            mesinPembangkit = new ObjectInputStream(fileMasuk);

            this.daftarKarya = (ArrayList<KaryaMusik>) mesinPembangkit.readObject();
            this.dataPendengar = (HashMap<String, Pendengar>) mesinPembangkit.readObject();
            KaryaMusik.setTotalKaryaCount(this.daftarKarya.size());

            System.out.println("-> [DESERIALIZATION] Data berhasil dimuat dari '" + DATA_FILE + "' ("
                    + daftarKarya.size() + " karya, " + dataPendengar.size() + " pendengar).");
            return true;
        } catch (Exception e) {
            System.out.println("-> [ERROR DESERIALIZATION] Gagal memuat data: " + e.getMessage());
            return false;
        } finally {
            if (mesinPembangkit != null) {
                try {
                    mesinPembangkit.close();
                } catch (Exception e) {
                    System.out.println("-> [ERROR DESERIALIZATION] Gagal menutup stream: " + e.getMessage());
                }
            }
        }
    }

    public void bacaLogStreaming() {
        System.out.println("\n--- Riwayat Log Sesi Streaming (" + LOG_FILE + ") ---");
        File fileLog = new File(LOG_FILE);
        if (!fileLog.exists()) {
            System.out.println("Belum ada file log streaming. Lakukan simulasi streaming (Menu 5) terlebih dahulu.");
            return;
        }

        Scanner mesinBaca = null;
        try {
            mesinBaca = new Scanner(fileLog);
            int nomorBaris = 1;
            while (mesinBaca.hasNextLine()) {
                System.out.println(nomorBaris + ". " + mesinBaca.nextLine());
                nomorBaris++;
            }
        } catch (FileNotFoundException e) {
            System.out.println("Gagal membuka file log: " + e.getMessage());
        } finally {
            if (mesinBaca != null) {
                mesinBaca.close();
            }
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
    
    public String getNamaLabel() {
        return this.namaLabel;
    }

    public int getJumlahPendengar() {
        return this.dataPendengar.size();
    }

    public String getSemuaKaryaTeks() {
        if (daftarKarya.isEmpty()) {
            return "Belum ada karya musik yang tersimpan di katalog.";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < daftarKarya.size(); i++) {
            sb.append(i + 1).append(". ")
              .append(daftarKarya.get(i).getInfoTeks())
              .append("\n");
        }
        return sb.toString();
    }

    public String cariKaryaLiveTeks(String kataKunci) {
        if (kataKunci == null || kataKunci.trim().isEmpty()) {
            return getSemuaKaryaTeks();
        }
        String key = kataKunci.trim().toLowerCase();
        StringBuilder sb = new StringBuilder();
        int nomor = 1;
        for (KaryaMusik k : daftarKarya) {
            if (k.getJudul().toLowerCase().contains(key) || k.getArtis().toLowerCase().contains(key)) {
                sb.append(nomor++).append(". ")
                  .append(k.getInfoTeks())
                  .append("\n");
            }
        }
        if (sb.length() == 0) {
            return "Tidak ada karya musik yang cocok dengan kata kunci: \"" + kataKunci + "\"";
        }
        return sb.toString();
    }
    
    public void setNamaLabel(String namaLabel) {
        this.namaLabel = namaLabel;
    }

    public boolean isIdPendengarTerdaftar(String id) {
        return dataPendengar.containsKey(id);
    }

    public ArrayList<KaryaMusik> getDaftarKarya() {
        return this.daftarKarya;
    }

    public ArrayList<Pendengar> getDaftarPendengar() {
        return new ArrayList<>(this.dataPendengar.values());
    }

    public void hapusKarya(int index) {
        if (index < 0 || index >= daftarKarya.size()) {
            throw new IndexOutOfBoundsException("Indeks karya musik tidak valid.");
        }
        daftarKarya.remove(index);
        KaryaMusik.setTotalKaryaCount(daftarKarya.size());
    }

    public KaryaMusik cariKaryaObjek(String judul) throws KaryaMusikTidakDitemukanException {
        for (KaryaMusik k : daftarKarya) {
            if (k.getJudul().equalsIgnoreCase(judul.trim())) {
                return k;
            }
        }
        throw new KaryaMusikTidakDitemukanException(
                "Karya musik dengan judul \"" + judul + "\" tidak terdaftar di katalog."
        );
    }

    public String bacaLogStreamingTeks() {
        File fileLog = new File(LOG_FILE);
        if (!fileLog.exists()) {
            return "Belum ada catatan sesi streaming pada " + LOG_FILE + ".";
        }
        StringBuilder sb = new StringBuilder();
        try (Scanner mesinBaca = new Scanner(fileLog)) {
            while (mesinBaca.hasNextLine()) {
                sb.append(mesinBaca.nextLine()).append("\n");
            }
        } catch (FileNotFoundException e) {
            return "Gagal membaca file log: " + e.getMessage();
        }
        return sb.toString();
    }
}