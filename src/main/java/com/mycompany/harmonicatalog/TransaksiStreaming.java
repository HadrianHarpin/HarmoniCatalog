package com.mycompany.harmonicatalog;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TransaksiStreaming {
    private static final String LOG_FILE = "log_streaming.txt";

    public static void prosesStreaming(Pendengar pendengar, KaryaMusik karya) {
        System.out.println("\n=======================================================================");
        System.out.println("                        STRUK SESI STREAMING                          ");
        System.out.println("=======================================================================");
        System.out.println("Pendengar : " + pendengar.getNama() + " (ID: " + pendengar.getIdPendengar() + ")");
        System.out.println("Karya     : " + karya.getJudul() + " oleh " + karya.getArtis());
        System.out.println("Status    : Berhasil dicatat dan disiarkan melalui sistem.");
        System.out.println("-----------------------------------------------------------------------");
        karya.putarPratinjau();
        karya.hitungEstimasiPendapatan();
        System.out.println("=======================================================================");

        String waktu = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        String catatanLog = String.format("[%s] Pendengar: %s (%s) | Karya: %s - %s%n",
                waktu, pendengar.getNama(), pendengar.getIdPendengar(), karya.getJudul(), karya.getArtis());

        FileWriter pipaTulis = null;
        try {
            pipaTulis = new FileWriter(LOG_FILE, true);
            pipaTulis.write(catatanLog);
            System.out.println("-> [FILE I/O] Log streaming dicatat ke '" + LOG_FILE + "'.");
        } catch (IOException e) {
            System.out.println("-> [ERROR FILE I/O] Gagal menulis log streaming: " + e.getMessage());
        } finally {
            if (pipaTulis != null) {
                try {
                    pipaTulis.close();
                } catch (IOException e) {
                    System.out.println("-> [ERROR FILE I/O] Gagal menutup FileWriter: " + e.getMessage());
                }
            }
        }
    }
}