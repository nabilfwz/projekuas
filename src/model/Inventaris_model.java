/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.sql.*;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.db;

/**
 *
 * @author Nabel
 */
public class Inventaris_model {
    private String id;
    private String nama;
    private String jenis;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getJenis() {
        return jenis;
    }

    public void setJenis(String jenis) {
        this.jenis = jenis;
    }
    
    public int insertData() throws SQLException{
        Connection conn = db.mycon();
        try {
            String sql = "INSERT INTO inventaris VALUES( ?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            
            pstmt.setString(1, this.id);
            pstmt.setString(2, this.nama);
            pstmt.setString(3, this.jenis);
            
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
    
    public ArrayList<ArrayList<Object>> getAllData() throws SQLException {
        Connection conn = db.mycon();
        try {
            ArrayList<ArrayList<Object>> listInventaris = new ArrayList<>();
            
            Statement s = conn.createStatement();
            ResultSet rs = s.executeQuery("SELECT * FROM inventaris");
            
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
    
    public ArrayList<ArrayList<Object>> getDataById(String nama) throws SQLException {
        Connection conn = db.mycon();
        try {
            ArrayList<ArrayList<Object>> listInventaris = new ArrayList<>();
            
            Statement s = conn.createStatement();
            ResultSet rs = s.executeQuery("SELECT * FROM inventaris WHERE nama LIKE '%"+nama+"%'");
            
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
    
    public int updateData() throws SQLException{
        Connection conn = db.mycon();
        try {
            String sql = "UPDATE inventaris SET nama=?, jenis=? WHERE id="+"'"+this.id+"'";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            
            pstmt.setString(1, this.nama);
            pstmt.setString(2, this.jenis);
            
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
    
    public int deleteData(String id) throws SQLException {
//        DELETE FROM product WHERE
        Connection conn = db.mycon();
        try {
            String sql = "DELETE FROM inventaris WHERE id=?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            
            pstmt.setString(1, id);
            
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
    
    public ArrayList<ArrayList<Object>> checkAvailableInventaris(String jenis, java.sql.Date tanggalPinjam, java.sql.Date tanggalKembali) throws SQLException {
        Connection conn = db.mycon();
        try {
            ArrayList<ArrayList<Object>> listInventaris = new ArrayList<>();

            Statement s = conn.createStatement();
            ResultSet rs = s.executeQuery("SELECT * FROM inventaris i WHERE (i.jenis = " + "'" + jenis + "'" + ") AND (i.id NOT IN ( SELECT p.id_inventaris FROM peminjaman p WHERE (p.status = 1) AND ((p.tanggal_pinjam <= " + "'" + tanggalKembali + "'" + " AND p.tanggal_kembali >= " + "'" + tanggalPinjam + "'" + ") OR (" + "'" + tanggalPinjam + "'" + " <= p.tanggal_pinjam AND " + "'" + tanggalKembali + "'" + " >= p.tanggal_kembali))));");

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
