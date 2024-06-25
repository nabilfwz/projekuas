/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.sql.*;
import java.util.ArrayList;
import model.db;

/**
 *
 * @author Nabel
 */
public class Peminjaman_model {

    private String id_inventaris;
    private int id_peminjam;
    private java.sql.Date tanggal_pinjam;
    private java.sql.Date tanggal_kembali;
    private int status;

    public void setId_inventaris(String id_inventaris) {
        this.id_inventaris = id_inventaris;
    }

    public void setId_peminjam(int id_peminjam) {
        this.id_peminjam = id_peminjam;
    }

    public void setTanggal_pinjam(Date tanggal_pinjam) {
        this.tanggal_pinjam = tanggal_pinjam;
    }

    public void setTanggal_kembali(Date tanggal_kembali) {
        this.tanggal_kembali = tanggal_kembali;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public int insertData() throws SQLException {
        Connection conn = db.mycon();
        try {
            String sql = "INSERT INTO peminjaman (id_inventaris, id_peminjam, tanggal_pinjam, tanggal_kembali) VALUES(?, ?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);

            pstmt.setString(1, this.id_inventaris);
            pstmt.setInt(2, this.id_peminjam);
            pstmt.setDate(3, this.tanggal_pinjam);
            pstmt.setDate(4, this.tanggal_kembali);

            int rowsAffected = pstmt.executeUpdate();

            return rowsAffected;
        } catch (SQLException ex) {
            throw ex;
        } finally {
            if (conn != null) {
                conn.close();
            }
        }
    }
    
    public ArrayList<ArrayList<Object>> getMyPeminjaman(int id) throws SQLException {
        Connection conn = db.mycon();
        try {
            ArrayList<ArrayList<Object>> listInventaris = new ArrayList<>();
            
            Statement s = conn.createStatement();
            ResultSet rs = s.executeQuery("SELECT i.id, i.nama, i.jenis, p.tanggal_pinjam, p.tanggal_kembali, p.status FROM inventaris i JOIN peminjaman p ON i.id = p.id_inventaris WHERE p.id_peminjam = " + id);
            
            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();
            
            while (rs.next()) {
                ArrayList<Object> row = new ArrayList<>();
                for (int i = 1; i <= columnCount; i++) {
                    Object value = rs.getObject(i);
                    row.add(value);
                }
                listInventaris.add(row);
            }
            return listInventaris;
        } catch (SQLException ex) {
            throw ex;
        } finally {
            if (conn != null) {
                conn.close();
            }
        }
    }
    
    public ArrayList<ArrayList<Object>> getMyPeminjamanByNama(int id, String nama) throws SQLException {
        Connection conn = db.mycon();
        try {
            ArrayList<ArrayList<Object>> listInventaris = new ArrayList<>();
            
            Statement s = conn.createStatement();
            ResultSet rs = s.executeQuery("SELECT i.id, i.nama, i.jenis, p.tanggal_pinjam, p.tanggal_kembali, p.status FROM inventaris i JOIN peminjaman p ON i.id = p.id_inventaris WHERE p.id_peminjam = " + id + " AND i.nama LIKE " + "'%" + nama + "%'");
            
            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();
            
            while (rs.next()) {
                ArrayList<Object> row = new ArrayList<>();
                for (int i = 1; i <= columnCount; i++) {
                    Object value = rs.getObject(i);
                    row.add(value);
                }
                listInventaris.add(row);
            }
            return listInventaris;
        } catch (SQLException ex) {
            throw ex;
        } finally {
            if (conn != null) {
                conn.close();
            }
        }
    }
}
