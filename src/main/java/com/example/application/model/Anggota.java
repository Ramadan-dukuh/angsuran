package com.example.application.model;

import java.sql.Date;

public class Anggota {
    private String noanggota;
    private String nama;
    private String tmplahir;
    private Date tgllahir;
    private String alamat;
    private String telepon;
    private String gender;

    public String getNoanggota() {
        return noanggota;
    }

    public void setNoanggota(String noanggota) {
        this.noanggota = noanggota;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getTmplahir() {
        return tmplahir;
    }

    public void setTmplahir(String tmplahir) {
        this.tmplahir = tmplahir;
    }

    public Date getTgllahir() {
        return tgllahir;
    }

    public void setTgllahir(Date tgllahir) {
        this.tgllahir = tgllahir;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public String getTelepon() {
        return telepon;
    }

    public void setTelepon(String telepon) {
        this.telepon = telepon;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }
}
