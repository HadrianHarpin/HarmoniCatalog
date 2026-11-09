package com.mycompany.harmonicatalog;

public class StudioRekaman {
    private String namaStudio;
    private int kapasitasAlat;

    public StudioRekaman(String namaStudio, int kapasitasAlat) {
        this.namaStudio = namaStudio;
        this.kapasitasAlat = kapasitasAlat;
    }

    public void bukaStudio() {
        System.out.println("-> " + namaStudio + " diaktifkan. Kapasitas perangkat mixing/rekaman: " + kapasitasAlat + " unit.");
    }
}