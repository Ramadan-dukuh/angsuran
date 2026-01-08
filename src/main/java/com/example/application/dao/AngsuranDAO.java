package com.example.application.dao;

import com.example.application.model.Angsuran;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import static com.example.application.conn.Koneksi.getConnection;

public class AngsuranDAO {
    private Connection kon;
    private PreparedStatement ps;
    private ResultSet rs;

    public AngsuranDAO() {
        kon = getConnection();
    }
    public List<Angsuran> getListAngsuran(String nopinjaman){
    List<Angsuran> listAngsuran = new ArrayList<>();
    try{
        ps = kon.prepareStatement("SELECT * FROM angsuran WHERE nopinjaman LIKE ?",
                ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_UPDATABLE);
        ps.setString(1, nopinjaman + "%");
        rs = ps.executeQuery();
        rs.beforeFirst();

        while (rs.next()) {
        Angsuran angsuran = new Angsuran();
            angsuran.setNopinjaman(rs.getString("nopinjaman"));
            angsuran.setAngsurke(rs.getInt("angsurke"));
            angsuran.setTglangsur(rs.getDate("tglangsur"));
            angsuran.setBesarangsur(rs.getBigDecimal("besarangsur"));
            angsuran.setSisapinjaman(rs.getBigDecimal("sisapinjaman"));
            angsuran.setNokaryawan(rs.getString("nokaryawan"));
        }
    }catch (SQLException e) {
        System.out.println("Error : " + e);
    }
        return listAngsuran;
    }
public Angsuran cariAngsuran(String nopinjaman){
    Angsuran angsuran = new Angsuran();
    try {
        ps = kon.prepareStatement("SELECT * FROM angsuran WHERE nopinjaman = ?", ResultSet.TYPE_SCROLL_SENSITIVE,
                ResultSet.CONCUR_UPDATABLE);
        ps.setString(1, nopinjaman);
        rs = ps.executeQuery();
        rs.beforeFirst();
        if (rs.next()) {
            angsuran.setNopinjaman(rs.getString("nopinjaman"));
            angsuran.setAngsurke(rs.getInt("angsurke"));
            angsuran.setTglangsur(rs.getDate("tglangsur"));
            angsuran.setBesarangsur(rs.getBigDecimal("besarangsur"));
            angsuran.setSisapinjaman(rs.getBigDecimal("sisapinjaman"));
            angsuran.setNokaryawan(rs.getString("nokaryawan"));
        } else {
            return null;
        }
    } catch (SQLException e) {
        System.out.println("Error : " + e);
        return null;
    }
    return angsuran;
}
    public void tambahAngsuran(Angsuran Angsuran){
String qry= "INSERT INTO angsuran (nopinjaman,angsurke,tglangsur,besarangsur,sisapinjaman,nokaryawan) +" +
        "VALUES (?,?,?,?,?,?)";
    }
    public static void main(String[] args) {
        AngsuranDAO dao = new AngsuranDAO();

        System.out.println("=== Tes getListAngsuran ===");
        List<Angsuran> list = dao.getListAngsuran("000001"); // Ganti sesuai nomor pinjaman di database
        for (Angsuran a : list) {
            System.out.println("No Pinjaman: " + a.getNopinjaman());
            System.out.println("Angsuran ke: " + a.getAngsurke());
            System.out.println("Tanggal: " + a.getTglangsur());
            System.out.println("Besar Angsuran: " + a.getBesarangsur());
            System.out.println("Sisa Pinjaman: " + a.getSisapinjaman());
            System.out.println("No Karyawan: " + a.getNokaryawan());
            System.out.println("---------------------------");
        }

        System.out.println("\n=== Tes cariAngsuran ===");
        Angsuran angsuran = dao.cariAngsuran("000001"); // Ganti dengan salah satu nomor pinjaman
        if (angsuran != null) {
            System.out.println("Ditemukan pinjaman: " + angsuran.getNopinjaman());
            System.out.println("Angsuran ke: " + angsuran.getAngsurke());
            System.out.println("Tanggal: " + angsuran.getTglangsur());
            System.out.println("Besar Angsuran: " + angsuran.getBesarangsur());
            System.out.println("Sisa Pinjaman: " + angsuran.getSisapinjaman());
            System.out.println("No Karyawan: " + angsuran.getNokaryawan());
        } else {
            System.out.println("Data tidak ditemukan.");
        }
    }
    public List<Object[]> getAngsuranView(String filter) {
        List<Object[]> listNilaiView = new ArrayList<>();
        String query = "SELECT * FROM angsuran";

        if (filter != null && !filter.isEmpty()) {
            query += " WHERE nopinjaman LIKE ? OR angsurke LIKE ? OR tlgangsur LIKE ? OR nokaryawan LIKE ?";
        }

        try {
            ps = kon.prepareStatement(query);

            if (filter != null && !filter.isEmpty()) {
                String param = "%" + filter + "%";
                ps.setString(1, param);
                ps.setString(2, param);
                ps.setString(3, param);
                ps.setString(4, param);
            }

            rs = ps.executeQuery();

            while (rs.next()) {
                Object[] row = new Object[6];
                row[0] = rs.getString("nopinjaman");
                row[1] = rs.getInt("angsurke");
                row[2] = rs.getDate("tglangsur");
                row[3] = rs.getBigDecimal("besarangsur");
                row[4] = rs.getBigDecimal("sisapinjaman");
                row[5] = rs.getString("nokaryawan");

                listNilaiView.add(row);
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }

        return listNilaiView;
    }
}
