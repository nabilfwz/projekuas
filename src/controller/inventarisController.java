/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.awt.Color;
import java.sql.*;
import model.Inventaris_model;
import view.Inventaris;

/**
 *
 * @author Nabel
 */
public class inventarisController {

    private Inventaris_model invmod;
    private Inventaris inventaris;

    public inventarisController(Inventaris inv) {
        this.inventaris = inv;
        this.invmod = new Inventaris_model();
    }

    public String storeData() throws SQLException {
//        invmod = new Inventaris_model();

        String id = inventaris.getIdTextField().getText();
        String nama = inventaris.getNamaTextField().getText();
        String jenis = inventaris.getJenisComboBox().getSelectedItem().toString();

        try {
            // cek ID
            if (!id.isBlank()) {
                if (id.length() != 4) {
                    return "ID harus 4 digit";
                } else {
                    invmod.setId(id);
                }
            } else {
                return "ID tidak boleh kosong";
            }

            // cek nama
            if (!nama.isBlank()) {
                invmod.setNama(nama);
            } else {
                return "Nama tidak boleh kosong";
            }

            invmod.setJenis(jenis);
        } catch (Exception e) {
            return e.getMessage();
        }

        if (invmod.insertData() > 0) {
            this.clearForm();
            return "Data berhasil ditambahkan";
        } else {
            return "Data gagal ditambahkan";
        }
    }

    public String updateData() throws SQLException {
//        invmod = new Inventaris_model();

        String id = inventaris.getIdTextField().getText();
        String nama = inventaris.getNamaTextField().getText();
        String jenis = inventaris.getJenisComboBox().getSelectedItem().toString();

        try {
            // cek ID
            if (!id.isBlank()) {
                if (id.length() != 4) {
                    return "ID harus 4 digit";
                } else {
                    invmod.setId(id);
                }
            } else {
                return "ID tidak boleh kosong";
            }

            // cek nama
            if (!nama.isBlank()) {
                invmod.setNama(nama);
            } else {
                return "Nama tidak boleh kosong";
            }

            invmod.setJenis(jenis);
        } catch (Exception e) {
            return e.getMessage();
        }

        if (invmod.updateData() > 0) {
            this.clearForm();
            return "Data berhasil diubah";
        } else {
            return "Data gagal diubah";
        }
    }

    public String deleteData() throws SQLException {
        try {
            String id = inventaris.getIdTextField().getText();
            if (invmod.deleteData(id) > 0) {
                this.clearForm();
                return "Data berhasil dihapus";
            } else {
                return "Data gagal dihapus";
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return "Data gagal dihapus";
        }
    }

    public void clearForm() {
        inventaris.getIdTextField().setText("");
        inventaris.getNamaTextField().setText("");
        inventaris.getJenisComboBox().setSelectedIndex(0);
        inventaris.getIdTextField().setEnabled(true);
    }
}
