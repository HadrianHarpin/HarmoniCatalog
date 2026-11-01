package com.mycompany.harmonicatalog;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Scanner;

public class HarmoniCatalog {
    
    public static void cariKarya(ArrayList<KaryaMusik> list, String keyword) throws KaryaMusikTidakDitemukanException {
        boolean ditemukan = false;
        System.out.println("\n---------------------------------------------------------------------------------------------------------");
        System.out.println("HASIL PENCARIAN BERDASARKAN KATA KUNCI: \"" + keyword + "\"");
        System.out.println("---------------------------------------------------------------------------------------------------------");
        
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getJudul().toLowerCase().contains(keyword.toLowerCase()) ||  
                list.get(i).getArtis().toLowerCase().contains(keyword.toLowerCase())) {
                list.get(i).tampilkanInfo();
                list.get(i).putarPratinjau();
                list.get(i).hitungEstimasiPendapatan();
                ditemukan = true;
            }
        }
        
        if (!ditemukan) {
            throw new KaryaMusikTidakDitemukanException("Gagal: Karya musik dengan kata kunci \"" + keyword + "\" tidak ditemukan.");
        }
        System.out.println("---------------------------------------------------------------------------------------------------------");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        ArrayList<KaryaMusik> daftarKarya = new ArrayList<>();
        
        HashMap<String, String> dataPendengar = new HashMap<>();

        try {
            daftarKarya.add(new LaguSingle("Hati-Hati di Jalan", "Tulus", 2022, "Pop", 242, "Spotify"));
            daftarKarya.add(new AlbumMusik("Manusia", "Tulus", 2022, "Pop", 10, "Trinity Optima"));
            daftarKarya.add(new PodcastMusik("Membuka Pikiran", "Deddy Corbuzier", 2024, "Talkshow", "Deddy Corbuzier", 45));
            
            dataPendengar.put("USER001", "Hadrian Harpin");
            dataPendengar.put("USER002", "Budi Santoso");
            dataPendengar.put("USER003", "Siti Aminah");
        } catch (Exception e) {
            System.out.println("Gagal inisialisasi data: " + e.getMessage());
        }

        int pilihan = 0;

        do {
            System.out.println("\n=======================================================================");
            System.out.println("         SISTEM MANAJEMEN KATALOG MUSIK (HARMONI CATALOG)        ");
            System.out.println("=======================================================================");
            System.out.println("1. Tambah Data Karya Musik Baru");
            System.out.println("2. Tampilkan Seluruh Katalog Musik (ArrayList)");
            System.out.println("3. Cari Karya Musik (Demo Custom Exception)");
            System.out.println("4. Manajemen Data Pendengar (Demo HashMap)");
            System.out.println("5. Simulasi Pemutaran Karya");
            System.out.println("6. Keluar");
            System.out.print("Pilih menu (1-6): ");

            try {
                if (scanner.hasNextInt()) {
                    pilihan = scanner.nextInt();
                    scanner.nextLine();
                } else {
                    throw new InputMismatchException("Input menu harus berupa angka bulat!");
                }

                switch (pilihan) {
                    case 1:
                        System.out.println("\n--- Pilih Tipe Karya Musik ---");
                        System.out.println("1. Lagu Single");
                        System.out.println("2. Album Musik");
                        System.out.println("3. Podcast Musik");
                        System.out.print("Pilih tipe (1-3): ");
                        int tipe = scanner.nextInt();
                        scanner.nextLine(); 

                        System.out.print("Masukkan Judul Karya     : ");
                        String judul = scanner.nextLine();
                        System.out.print("Masukkan Nama Artis/Band : ");
                        String artis = scanner.nextLine();
                        System.out.print("Masukkan Tahun Rilis     : ");
                        int tahun = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Masukkan Genre           : ");
                        String genre = scanner.nextLine();

                        if (tipe == 1) {
                            System.out.print("Masukkan Durasi (detik)  : ");
                            int durasi = scanner.nextInt();
                            scanner.nextLine();
                            System.out.print("Platform Eksklusif       : ");
                            String platform = scanner.nextLine();

                            daftarKarya.add(new LaguSingle(judul, artis, tahun, genre, durasi, platform));
                            System.out.println("-> Single Berhasil Ditambahkan ke ArrayList!");
                            
                        } else if (tipe == 2) {
                            System.out.print("Masukkan Jumlah Track    : ");
                            int jumlahTrack = scanner.nextInt();
                            scanner.nextLine();
                            System.out.print("Nama Record Label        : ");
                            String label = scanner.nextLine();

                            daftarKarya.add(new AlbumMusik(judul, artis, tahun, genre, jumlahTrack, label));
                            System.out.println("-> Album Berhasil Ditambahkan ke ArrayList!");
                            
                        } else if (tipe == 3) {
                            System.out.print("Masukkan Nama Host       : ");
                            String host = scanner.nextLine();
                            System.out.print("Masukkan Nomor Episode   : ");
                            int eps = scanner.nextInt();
                            scanner.nextLine();

                            daftarKarya.add(new PodcastMusik(judul, artis, tahun, genre, host, eps));
                            System.out.println("-> Podcast Musik Berhasil Ditambahkan ke ArrayList!");
                            
                        } else {
                            System.out.println("Pilihan tipe tidak valid!");
                        }
                        break;

                    case 2:
                        System.out.println("\n=========================================================================================================");
                        System.out.println("                                    DAFTAR KATALOG KARYA MUSIK (ARRAYLIST)                                ");
                        System.out.println("=========================================================================================================");
                        if (daftarKarya.isEmpty()) {
                            System.out.println("Katalog masih kosong.");
                        } else {
                            for (int i = 0; i < daftarKarya.size(); i++) {
                                System.out.print((i + 1) + ". ");
                                daftarKarya.get(i).tampilkanInfo();
                                daftarKarya.get(i).putarPratinjau();
                                daftarKarya.get(i).hitungEstimasiPendapatan();
                                
                                if (daftarKarya.get(i) instanceof DapatDidownload) {
                                    DapatDidownload itemDownload = (DapatDidownload) daftarKarya.get(i);
                                    itemDownload.prosesDownload();
                                }

                                if (daftarKarya.get(i) instanceof DapatDibagikan) {
                                    DapatDibagikan itemShare = (DapatDibagikan) daftarKarya.get(i);
                                    itemShare.bagikanKeSosmed("WhatsApp");
                                }
                                System.out.println("---------------------------------------------------------------------------------------------------------");
                            }
                        }
                        System.out.println("Total Objek dalam ArrayList: " + daftarKarya.size() + " (Static Counter: " + KaryaMusik.getTotalKaryaCount() + ")");
                        System.out.println("=========================================================================================================");
                        break;

                    case 3:
                        System.out.println("\n--- Menu Pencarian Karya Musik (Try-Catch-Finally & Custom Exception) ---");
                        System.out.print("Masukkan Kata Kunci Judul/Artis: ");
                        String keyword = scanner.nextLine();
                        
                        try {
                            cariKarya(daftarKarya, keyword);
                        } catch (KaryaMusikTidakDitemukanException e) {
                            System.out.println("[Peringatan Exception] " + e.getMessage());
                        } finally {
                            System.out.println("[Blok Finally] Sesi pencarian katalog selesai dieksekusi.");
                        }
                        break;

                    case 4:
                        System.out.println("\n--- Manajemen Data Pendengar (Demo HashMap) ---");
                        System.out.println("1. Tambah Pendengar Baru (.put)");
                        System.out.println("2. Cari Pendengar via ID (.containsKey & .get)");
                        System.out.println("3. Tampilkan Semua Pendengar (.keySet & .size)");
                        System.out.print("Pilih opsi manajemen (1-3): ");
                        int menuHashMap = scanner.nextInt();
                        scanner.nextLine();

                        if (menuHashMap == 1) {
                            System.out.print("Masukkan ID Pendengar (sebagai Key)   : ");
                            String idKey = scanner.nextLine();
                            System.out.print("Masukkan Nama Lengkap (sebagai Value): ");
                            String namaVal = scanner.nextLine();

                            dataPendengar.put(idKey, namaVal);
                            System.out.println("-> Berhasil menambahkan data pendengar ke HashMap!");
                        } else if (menuHashMap == 2) {
                            System.out.print("Masukkan ID Pendengar yang dicari: ");
                            String searchId = scanner.nextLine();

                            if (dataPendengar.containsKey(searchId)) {
                                System.out.println("-> Ditemukan! Nama Pendengar: " + dataPendengar.get(searchId));
                            } else {
                                System.out.println("-> Pendengar dengan ID '" + searchId + "' tidak terdaftar.");
                            }
                        } else if (menuHashMap == 3) {
                            System.out.println("Total Pendengar Terdaftar: " + dataPendengar.size());
                            for (String keyId : dataPendengar.keySet()) {
                                System.out.println("- ID: " + keyId + " | Nama: " + dataPendengar.get(keyId));
                            }
                        } else {
                            System.out.println("Pilihan menu HashMap tidak valid!");
                        }
                        break;

                    case 5:
                        if (daftarKarya.isEmpty()) {
                            System.out.println("\nKatalog masih kosong.");
                            break;
                        }
                        System.out.println("\n--- SIMULASI PEMUTARAN KARYA ---");
                        for (int i = 0; i < daftarKarya.size(); i++) {
                            System.out.printf("%d. %s - %s [%s]%n", (i + 1), daftarKarya.get(i).getJudul(), daftarKarya.get(i).getArtis(), daftarKarya.get(i).getClass().getSimpleName());
                        }
                        System.out.print("Pilih nomor karya yang ingin diputar: ");
                        int indeks = scanner.nextInt() - 1;
                        scanner.nextLine();

                        if (indeks >= 0 && indeks < daftarKarya.size()) {
                            daftarKarya.get(indeks).putarPratinjau();
                        } else {
                            System.out.println("Indeks tidak ditemukan!");
                        }
                        break;

                    case 6:
                        System.out.println("\nTerima kasih telah menggunakan HarmoniCatalog!");
                        break;

                    default:
                        System.out.println("Pilihan menu tidak valid. Silakan coba lagi.");
                }

            } catch (InputMismatchException e) {
                System.out.println("[ERROR SISTEM] Input tidak valid! Harap masukkan format angka yang sesuai.");
                scanner.nextLine(); // Clear buffer
            } catch (Exception e) {
                System.out.println("[ERROR SISTEM] Terjadi kesalahan: " + e.getMessage());
            }

        } while (pilihan != 6);

        scanner.close();
    }
}