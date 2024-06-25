/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import model.Peminjaman_model;
import view.Peminjaman;

/**
 *
 * @author Nabel
 */
public class peminjamanController {

    private Peminjaman_model pinjamMod;
    private Peminjaman peminjaman;

    public peminjamanController(Peminjaman peminjaman) {
        this.peminjaman = peminjaman;
        this.pinjamMod = new Peminjaman_model();
    }

    public String storeDataPinjam() {
        String id_inventaris = peminjaman.getIdInvTextField().getText();

        if (id_inventaris.isBlank()) {
            return "Silakan klik button cari diatas dan pilih barang yang akan dipinjam melalui tabel!";
        } else {
            int id_peminjam = peminjaman.getUserLoginId();
            java.util.Date tglPinjamChoooser = peminjaman.gettPinjamDateChooser().getDate();
            java.util.Date tglKembaliChoooser = peminjaman.gettKembaliDateChooser().getDate();

            if (tglPinjamChoooser == null || tglKembaliChoooser == null) {
                return "Tanggal pinjam dan kembali wajib diisi!";
            } else {
                
                java.sql.Date tglPinjam = new java.sql.Date(tglPinjamChoooser.getTime());
                java.sql.Date tglKembali = new java.sql.Date(tglKembaliChoooser.getTime());
                try {
                    pinjamMod.setId_inventaris(id_inventaris);
                    pinjamMod.setId_peminjam(id_peminjam);
                    pinjamMod.setTanggal_pinjam(tglPinjam);
                    pinjamMod.setTanggal_kembali(tglKembali);

                    if (pinjamMod.insertData() > 0) {
                        this.clearForm();
                        return "Peminjaman berhasil diajukan";
                    } else {
                        return "Peminjaman gagal diajukan";
                    }
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                    return "Peminjaman gagal diajukan";
                }
            }
        }
    }
    
    public void clearForm() {
        peminjaman.gettPinjamDateChooser().setDate(null);
        peminjaman.gettKembaliDateChooser().setDate(null);
        peminjaman.getIdInvTextField().setText("");
        peminjaman.getIdInvTextField().setEnabled(true);
        peminjaman.getBarangTextField().setText("");
        peminjaman.getIdInvTextField().setEnabled(true);
    }
}
