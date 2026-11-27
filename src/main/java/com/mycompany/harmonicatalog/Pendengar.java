package com.mycompany.harmonicatalog;

import java.io.Serializable;

public class Pendengar implements Serializable {
    private static final long serialVersionUID = 1L;

    private String idPendengar;
    private String nama;

    public Pendengar(String idPendengar, String nama) {
        this.idPendengar = idPendengar;
        this.nama = nama;
    }

    public String getIdPendengar() {
        return idPendengar;
    }

    public String getNama() {
        return nama;
    }
}