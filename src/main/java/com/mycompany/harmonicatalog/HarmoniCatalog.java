package com.mycompany.harmonicatalog;

import java.util.InputMismatchException;
import java.util.Scanner;

public class HarmoniCatalog {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ManajemenHarmoni harmoniManager = new ManajemenHarmoni("Harmoni Music Label & Catalog");
        harmoniManager.bukaLabel();

        boolean berhasilMuat = harmoniManager.muatDataDariFile();

        if (!berhasilMuat) {
            try {
                harmoniManager.tambahKarya(new LaguSingle("Hati-Hati di Jalan", "Tulus", 2022, "Pop", 242, "Spotify"));
                harmoniManager.tambahKarya(new AlbumMusik("Manusia", "Tulus", 2022, "Pop", 10, "Trinity Optima"));
                harmoniManager.tambahKarya(new PodcastMusik("Membuka Pikiran", "Deddy Corbuzier", 2024, "Talkshow", "Deddy Corbuzier", 45));
                harmoniManager.tambahKarya(new LaguSingle("Somewhere Only We Know", "Keane", 2004, "Alternative Rock", 237, "Apple Music"));

                harmoniManager.tambahPendengar(new Pendengar("USER001", "Hadrian Harpin"));
                harmoniManager.tambahPendengar(new Pendengar("USER002", "Budi Santoso"));
                harmoniManager.tambahPendengar(new Pendengar("USER003", "Siti Aminah"));
            } catch (Exception e) {
                System.out.println("Gagal inisialisasi data awal: " + e.getMessage());
            }
        }

        int pilihan = 0;

        do {
            System.out.println("\n=======================================================================");
            System.out.println("         SISTEM MANAJEMEN KATALOG MUSIK (HARMONI CATALOG)              ");
            System.out.println("=======================================================================");
            System.out.println("1. Tambah Data Karya Musik Baru");
            System.out.println("2. Tampilkan Seluruh Katalog Musik");
            System.out.println("3. Cari Karya Musik (Demo Custom Exception)");
            System.out.println("4. Manajemen Data Pendengar (Demo HashMap)");
            System.out.println("5. Simulasi Sesi Streaming (Demo Association & File Write)");
            System.out.println("6. Baca File Log Streaming (Demo File I/O Teks)");
            System.out.println("7. Simpan & Keluar (Demo Serialization)");
            System.out.print("Pilih menu (1-7): ");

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

                            harmoniManager.tambahKarya(new LaguSingle(judul, artis, tahun, genre, durasi, platform));

                        } else if (tipe == 2) {
                            System.out.print("Masukkan Jumlah Track    : ");
                            int jumlahTrack = scanner.nextInt();
                            scanner.nextLine();
                            System.out.print("Nama Record Label        : ");
                            String label = scanner.nextLine();

                            harmoniManager.tambahKarya(new AlbumMusik(judul, artis, tahun, genre, jumlahTrack, label));

                        } else if (tipe == 3) {
                            System.out.print("Masukkan Nama Host       : ");
                            String host = scanner.nextLine();
                            System.out.print("Masukkan Nomor Episode   : ");
                            int eps = scanner.nextInt();
                            scanner.nextLine();

                            harmoniManager.tambahKarya(new PodcastMusik(judul, artis, tahun, genre, host, eps));

                        } else {
                            System.out.println("Pilihan tipe tidak valid!");
                        }
                        break;

                    case 2:
                        System.out.println("\n=========================================================================================================");
                        System.out.println("                                      DAFTAR KATALOG KARYA MUSIK                                         ");
                        System.out.println("=========================================================================================================");
                        harmoniManager.lihatSemuaKarya();
                        System.out.println("Total Objek dalam Katalog: " + harmoniManager.getJumlahKarya() + " (Static Counter: " + KaryaMusik.getTotalKaryaCount() + ")");
                        System.out.println("=========================================================================================================");
                        break;

                    case 3:
                        System.out.println("\n--- Menu Pencarian Karya Musik (Try-Catch & Custom Exception) ---");
                        System.out.print("Masukkan Kata Kunci Judul/Artis: ");
                        String keyword = scanner.nextLine();

                        try {
                            harmoniManager.cariKarya(keyword);
                        } catch (KaryaMusikTidakDitemukanException e) {
                            System.out.println("[Peringatan Exception] " + e.getMessage());
                        }
                        break;

                    case 4:
                        System.out.println("\n--- Manajemen Data Pendengar (Demo HashMap) ---");
                        System.out.println("1. Tambah Pendengar Baru");
                        System.out.println("2. Cari Pendengar via ID");
                        System.out.println("3. Tampilkan Semua Pendengar");
                        System.out.print("Pilih opsi manajemen (1-3): ");
                        int menuHashMap = scanner.nextInt();
                        scanner.nextLine();

                        if (menuHashMap == 1) {
                            System.out.print("Masukkan ID Pendengar (Key) : ");
                            String idKey = scanner.nextLine();
                            System.out.print("Masukkan Nama Lengkap (Val) : ");
                            String namaVal = scanner.nextLine();

                            harmoniManager.tambahPendengar(new Pendengar(idKey, namaVal));
                        } else if (menuHashMap == 2) {
                            System.out.print("Masukkan ID Pendengar yang dicari: ");
                            harmoniManager.cariPendengar(scanner.nextLine());
                        } else if (menuHashMap == 3) {
                            harmoniManager.lihatSemuaPendengar();
                        } else {
                            System.out.println("Pilihan menu HashMap tidak valid!");
                        }
                        break;

                    case 5:
                        System.out.println("\n--- SIMULASI SESI STREAMING (Demo Association) ---");
                        System.out.print("Masukkan ID Pendengar: ");
                        String inputId = scanner.nextLine();
                        Pendengar peminjam = harmoniManager.getPendengar(inputId);

                        if (peminjam == null) {
                            System.out.println("Gagal: Pendengar belum terdaftar di sistem.");
                        } else if (harmoniManager.getJumlahKarya() == 0) {
                            System.out.println("Gagal: Belum ada karya musik di katalog.");
                        } else {
                            harmoniManager.lihatSemuaKarya();
                            System.out.print("Pilih nomor karya yang ingin distreaming: ");
                            int noKarya = scanner.nextInt() - 1;
                            scanner.nextLine();

                            if (noKarya >= 0 && noKarya < harmoniManager.getJumlahKarya()) {
                                KaryaMusik itemKarya = harmoniManager.getKaryaInt(noKarya);
                                TransaksiStreaming.prosesStreaming(peminjam, itemKarya);
                            } else {
                                System.out.println("Nomor karya tidak valid!");
                            }
                        }
                        break;

                    case 6:
                        harmoniManager.bacaLogStreaming();
                        break;

                    case 7:
                        System.out.println("\nMenyimpan data katalog dan pendengar ke penyimpanan...");
                        harmoniManager.simpanDataKeFile();
                        System.out.println("Terima kasih telah menggunakan HarmoniCatalog!");
                        break;

                    default:
                        System.out.println("Pilihan menu tidak valid. Silakan coba lagi.");
                }

            } catch (InputMismatchException e) {
                System.out.println("[ERROR SISTEM] Input tidak valid! Harap masukkan format angka yang sesuai.");
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("[ERROR SISTEM] Terjadi kesalahan: " + e.getMessage());
            }

        } while (pilihan != 7);

        scanner.close();
    }
}