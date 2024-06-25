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
public class User_model {

    private String nama;
    private String nim;
    private String kelas;
    private String email;
    private String password;
    private String role;

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getNim() {
        return nim;
    }

    public void setNim(String nim) {
        this.nim = nim;
    }

    public String getKelas() {
        return kelas;
    }

    public void setKelas(String kelas) {
        this.kelas = kelas;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public int login() throws SQLException {
        Connection conn = db.mycon();
        try {
            String sql = "SELECT * FROM user WHERE email=? AND password=?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            
            pstmt.setString(1, this.email);
            pstmt.setString(2, this.password);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return 1; // Login berhasil
            } else {
                return 0; // Login gagal
            }
        } catch (SQLException ex) {
            throw ex;
        } finally {
            if (conn != null) {
                conn.close();
            }
        }
    }

    public ArrayList<String> getUserLogin(String email) throws SQLException {
        Connection conn = db.mycon();
        ArrayList<String> userLogin = new ArrayList<String>();
        try {
            String sql = "SELECT nama,id,role FROM user WHERE email=?";
            PreparedStatement pstmt = conn.prepareStatement(sql);

            pstmt.setString(1, email);

            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                String nama = rs.getString("nama");
                String id = rs.getString("id");
                String role = rs.getString("role");
                userLogin.add(id);
                userLogin.add(nama);
                userLogin.add(role);
            }
        } catch (SQLException ex) {
            throw ex;
        } finally {
            if (conn != null) {
                conn.close();
            }
        }
        return userLogin;
    }
    
    public ArrayList<ArrayList<Object>> getAllMhs() throws SQLException {
        Connection conn = db.mycon();
        try {
            ArrayList<ArrayList<Object>> listMhs = new ArrayList<>();
            
            Statement s = conn.createStatement();
            ResultSet rs = s.executeQuery("SELECT nim,nama,kelas FROM user WHERE role = 'Mahasiswa'");
            
            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();
            
            while (rs.next()) {
                ArrayList<Object> row = new ArrayList<>();
                for (int i = 1; i <= columnCount; i++) {
                    Object value = rs.getObject(i);
                    row.add(value);
                }
                listMhs.add(row);
            }
            return listMhs;
        } catch (SQLException ex) {
            throw ex;
        } finally {
            if (conn != null) {
                conn.close();
            }
        }
    }
    
    public ArrayList<ArrayList<Object>> getMhsByName(String nama) throws SQLException {
        Connection conn = db.mycon();
        try {
            ArrayList<ArrayList<Object>> listMhs = new ArrayList<>();
            
            Statement s = conn.createStatement();
            ResultSet rs = s.executeQuery("SELECT nim,nama,kelas FROM user WHERE nama LIKE " + "'%" + nama + "%' AND role = 'Mahasiswa'");
            
            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();
            
            while (rs.next()) {
                ArrayList<Object> row = new ArrayList<>();
                for (int i = 1; i <= columnCount; i++) {
                    Object value = rs.getObject(i);
                    row.add(value);
                }
                listMhs.add(row);
            }
            return listMhs;
        } catch (SQLException ex) {
            throw ex;
        } finally {
            if (conn != null) {
                conn.close();
            }
        }
    }
}
