package com.mycompany.harmonicatalog;

public class TransaksiStreaming {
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
    }
}