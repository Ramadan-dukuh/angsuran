package com.example.application.model;

import java.math.BigDecimal;
import java.util.Date;

public class Angsuran {
    private String nopinjaman;
    private int angsurke;
    private Date tglangsur;
    private BigDecimal besarangsur;
    private BigDecimal sisapinjaman;
    private String nokaryawan;

    public String getNopinjaman() {
        return nopinjaman;
    }

    public void setNopinjaman(String nopinjaman) {
        this.nopinjaman = nopinjaman;
    }

    public int getAngsurke() {
        return angsurke;
    }

    public void setAngsurke(int angsurke) {
        this.angsurke = angsurke;
    }

    public Date getTglangsur() {
        return tglangsur;
    }

    public void setTglangsur(Date tglangsur) {
        this.tglangsur = tglangsur;
    }

    public BigDecimal getBesarangsur() {
        return besarangsur;
    }

    public void setBesarangsur(BigDecimal besarangsur) {
        this.besarangsur = besarangsur;
    }

    public BigDecimal getSisapinjaman() {
        return sisapinjaman;
    }

    public void setSisapinjaman(BigDecimal sisapinjaman) {
        this.sisapinjaman = sisapinjaman;
    }

    public String getNokaryawan() {
        return nokaryawan;
    }

    public void setNokaryawan(String nokaryawan) {
        this.nokaryawan = nokaryawan;
    }
}
