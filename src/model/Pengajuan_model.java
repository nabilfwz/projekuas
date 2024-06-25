/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

/**
 *
 * @author Nabel
 */
public class Pengajuan_model {
    
    public Pengajuan_model() {
    }
    
    public void updatePengajuan(int id, int status) throws SQLException{
        Connection conn = db.mycon();
        try {
            String sql = "UPDATE peminjaman SET status=? WHERE id=?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            
            pstmt.setInt(1, status);
            pstmt.setInt(2, id);
            
            pstmt.executeUpdate();
         
        } catch (SQLException ex) {
            throw ex;
        } finally {
            if (conn != null) {
                conn.close();
            }
        }
    }
    
    public ArrayList<ArrayList<Object>> getAllPengajuan() throws SQLException {
        Connection conn = db.mycon();
        try {
            ArrayList<ArrayList<Object>> listPengajuan = new ArrayList<>();
            
            Statement s = conn.createStatement();
            ResultSet rs = s.executeQuery("SELECT p.id, i.id, i.nama, u.nama, u.nim, p.tanggal_pinjam, p.tanggal_kembali, p.status FROM inventaris i JOIN peminjaman p ON i.id = p.id_inventaris JOIN user u ON u.id = p.id_peminjam WHERE p.status = 0");
            
            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();
            
            while (rs.next()) {
                ArrayList<Object> row = new ArrayList<>();
                for (int i = 1; i <= columnCount; i++) {
                    Object value = rs.getObject(i);
                    row.add(value);
                }
                listPengajuan.add(row);
            }
            return listPengajuan;
        } catch (SQLException ex) {
            throw ex;
        } finally {
            if (conn != null) {
                conn.close();
            }
        }
    }
    
    public ArrayList<ArrayList<Object>> getAllPeminjaman() throws SQLException {
        Connection conn = db.mycon();
        try {
            ArrayList<ArrayList<Object>> listPengajuan = new ArrayList<>();
            
            Statement s = conn.createStatement();
            ResultSet rs = s.executeQuery("SELECT p.id, i.id, i.nama, u.nama, u.nim, p.tanggal_pinjam, p.tanggal_kembali, p.status FROM inventaris i JOIN peminjaman p ON i.id = p.id_inventaris JOIN user u ON u.id = p.id_peminjam");
            
            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();
            
            while (rs.next()) {
                ArrayList<Object> row = new ArrayList<>();
                for (int i = 1; i <= columnCount; i++) {
                    Object value = rs.getObject(i);
                    row.add(value);
                }
                listPengajuan.add(row);
            }
            return listPengajuan;
        } catch (SQLException ex) {
            throw ex;
        } finally {
            if (conn != null) {
                conn.close();
            }
        }
    }
}
