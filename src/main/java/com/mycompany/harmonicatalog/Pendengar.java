package com.mycompany.harmonicatalog;

import java.io.Serializable;

public class Pendengar implements Serializable {
    private static final long serialVersionUID = 1L;

    private String idPendengar;
    private String nama;
    private String email;

    public Pendengar(String idPendengar, String nama) {
        this(idPendengar, nama, "-");
    }

    public Pendengar(String idPendengar, String nama, String email) {
        this.idPendengar = idPendengar;
        this.nama = nama;
        this.email = email;
    }

    public String getIdPendengar() {
        return idPendengar;
    }

    public String getNama() {
        return nama;
    }

    public String getEmail() {
        return (email == null || email.isBlank()) ? "-" : email;
    }
}