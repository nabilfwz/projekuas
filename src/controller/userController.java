/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.User_model;
import view.HomeAdmin;
import view.HomeMhs;
import view.Login;

/**
 *
 * @author Nabel
 */
public class userController {

    private User_model userMod;
    private Login login;

    public userController(Login login) {
        this.login = login;
        this.userMod = new User_model();
    }

    public void userLogin() throws SQLException {
        String email = login.getEmailTextField().getText();
        String password = new String(login.getPasswordField().getPassword());

        try {
            userMod.setEmail(email);
            userMod.setPassword(password);
            ArrayList<String> userLogin = userMod.getUserLogin(email);
            
            if (!userLogin.isEmpty()) {
                String nama = userLogin.get(1);
                int id = Integer.parseInt(userLogin.get(0));
                String role = userLogin.get(2);

                if (userMod.login() > 0) {
                    if (role.equals("Admin")) {
                        HomeAdmin admin = new HomeAdmin(nama, id);
                        admin.setVisible(true);
                        login.setVisible(false);
                    } else {
                        HomeMhs mhs = new HomeMhs(nama, id);
                        mhs.setVisible(true);
                        login.setVisible(false);
                    }
                } else {
                    JOptionPane.showMessageDialog(login, "Email atau Password salah");
                }
            } else {
                JOptionPane.showMessageDialog(login, "Email tidak terdaftar!");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
