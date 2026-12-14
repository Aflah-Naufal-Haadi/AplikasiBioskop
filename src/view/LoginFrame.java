package view;

import model.User;
import dao.UserDao;
import dao.UserDaoImpl;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginFrame extends JFrame {
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private UserDao userDao = new UserDaoImpl();

    public LoginFrame() {
        setTitle("Login Aplikasi Bioskop");
        setSize(350, 220);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Judul Atas
        JLabel lblJudul = new JLabel("LOGIN BIOSKOP", SwingConstants.CENTER);
        lblJudul.setFont(new Font("Arial", Font.BOLD, 16));
        add(lblJudul, BorderLayout.NORTH);

        // Form Tengah (2 baris, 2 kolom)
        JPanel panelForm = new JPanel(new GridLayout(2, 2, 10, 10));
        panelForm.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        panelForm.add(new JLabel("Username:"));
        txtUsername = new JTextField();
        panelForm.add(txtUsername);

        panelForm.add(new JLabel("Password:"));
        txtPassword = new JPasswordField();
        panelForm.add(txtPassword);

        add(panelForm, BorderLayout.CENTER);

        //Tombol Bawah
        JPanel panelTombol = new JPanel(new FlowLayout());
        btnLogin = new JButton("Masuk");
        panelTombol.add(btnLogin);
        add(panelTombol, BorderLayout.SOUTH);

        //Aksi saat tombol masuk di klik
        btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                prosesLogin();
            }
        });

    }


    private void prosesLogin() {
        String username = txtUsername.getText();
        String password = new String(txtPassword.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Username dan Password harus diisi!");
            return;
        }

        try {
            User user = userDao.login(username, password);
            if (user != null) {
                JOptionPane.showMessageDialog(this, "Login Berhasil! Halo, " + user.getNamaLengkap());
                new MainDashboard(user).setVisible(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Username atau Password salah");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }

    }
}