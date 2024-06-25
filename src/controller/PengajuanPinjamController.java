/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import model.Pengajuan_model;
import view.PengajuanPeminjaman;

/**
 *
 * @author Nabel
 */
public class PengajuanPinjamController {

    private Pengajuan_model pengajuanMod;
    private PengajuanPeminjaman pengajuan;

    public PengajuanPinjamController(PengajuanPeminjaman pengajuan) {
        this.pengajuan = pengajuan;
        this.pengajuanMod = new Pengajuan_model();
    }

    public void updatePengajuan(int id,int status) {
        try {
            pengajuanMod.updatePengajuan(id, status);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
