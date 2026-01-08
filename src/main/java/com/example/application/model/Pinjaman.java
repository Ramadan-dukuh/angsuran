package com.example.application.model;

import java.math.BigDecimal;
import java.sql.Date;

public class Pinjaman {

    private String nopinjaman;
    private String noanggota;
    private Date tglpinjaman;
    private BigDecimal pokokpinjaman;
    private BigDecimal bungapinjaman;
    private int lamapinjaman;
    private BigDecimal angsurpokok;
    private BigDecimal angsurbunga;
    private String accpetugas;

    public String getNopinjaman() {
        return nopinjaman;
    }

    public void setNopinjaman(String nopinjaman) {
        this.nopinjaman = nopinjaman;
    }

    public String getNoanggota() {
        return noanggota;
    }

    public void setNoanggota(String noanggota) {
        this.noanggota = noanggota;
    }

    public Date getTglpinjaman() {
        return tglpinjaman;
    }

    public void setTglpinjaman(Date tglpinjaman) {
        this.tglpinjaman = tglpinjaman;
    }

    public BigDecimal getPokokpinjaman() {
        return pokokpinjaman;
    }

    public void setPokokpinjaman(BigDecimal pokokpinjaman) {
        this.pokokpinjaman = pokokpinjaman;
    }

    public BigDecimal getBungapinjaman() {
        return bungapinjaman;
    }

    public void setBungapinjaman(BigDecimal bungapinjaman) {
        this.bungapinjaman = bungapinjaman;
    }

    public int getLamapinjaman() {
        return lamapinjaman;
    }

    public void setLamapinjaman(int lamapinjaman) {
        this.lamapinjaman = lamapinjaman;
    }

    public BigDecimal getAngsurpokok() {
        return angsurpokok;
    }

    public void setAngsurpokok(BigDecimal angsurpokok) {
        this.angsurpokok = angsurpokok;
    }

    public BigDecimal getAngsurbunga() {
        return angsurbunga;
    }

    public void setAngsurbunga(BigDecimal angsurbunga) {
        this.angsurbunga = angsurbunga;
    }

    public String getAccpetugas() {
        return accpetugas;
    }

    public void setAccpetugas(String accpetugas) {
        this.accpetugas = accpetugas;
    }
}
