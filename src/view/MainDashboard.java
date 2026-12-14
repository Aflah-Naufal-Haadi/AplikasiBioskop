package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import model.User;

public class MainDashboard  extends JFrame {
    private User userLogin;
    private CardLayout cardLayout;
    private JPanel panelIsi;

    public MainDashboard(User user) {
        this.userLogin = user;

        setTitle("Sistem Tiket Bioskop - " + user.getRole());
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // panel emnu kiri
        JPanel panelMenu = new JPanel(new GridLayout(8, 1, 5, 10));
        panelMenu.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        panelMenu.setBackground(Color.LIGHT_GRAY);

        JLabel lblinfo = new JLabel("Halo, " +user.getNamaLengkap(), SwingConstants.CENTER);
        lblinfo.setFont(new Font("Arial", Font.BOLD, 13));
        panelMenu.add(lblinfo);

        JButton btnFilm = new JButton("Data Film");
        JButton btnStudio = new JButton("Data Studio");
        JButton btnJadwal = new JButton("Jadwal Tayang");
        JButton btnTransaksi = new JButton("Transaksi Tiket");
        JButton btnRiwayat = new JButton("Riwayat Transaksi");
        JButton btnLogout = new JButton("Logout");

        // Hak Akses: Admin bisa semua menu, Kasir hanya Transaksi & Riwayat
        if (user.getRole().equalsIgnoreCase("Admin")) {
            panelMenu.add(btnFilm);
            panelMenu.add(btnStudio);
            panelMenu.add(btnJadwal);
            panelMenu.add(btnTransaksi);
            panelMenu.add(btnRiwayat);
        } else {
            panelMenu.add(btnTransaksi);
            panelMenu.add(btnRiwayat);
        }
        panelMenu.add(btnLogout);

        add(panelMenu, BorderLayout.WEST);

        // --- PANEL ISI TENGAH (CARDLAYOUT) ---
        cardLayout = new CardLayout();
        panelIsi = new JPanel(cardLayout);

        // Panel sementara (nanti diganti panel asli dari anggota 2, 3, 4, 5)
        panelIsi.add(buatPanelSementara("Halaman Data Film (Anggota 2)"), "FILM");
        panelIsi.add(buatPanelSementara("Halaman Data Studio (Anggota 3)"), "STUDIO");
        panelIsi.add(buatPanelSementara("Halaman Jadwal Tayang (Anggota 3)"), "JADWAL");
        panelIsi.add(buatPanelSementara("Halaman Transaksi Tiket & QRIS (Anggota 4)"), "TRANSAKSI");
        panelIsi.add(buatPanelSementara("Halaman Riwayat Transaksi (Anggota 5)"), "RIWAYAT");

        add(panelIsi, BorderLayout.CENTER);

        // Layar pertama yang muncul saat masuk
        if (user.getRole().equalsIgnoreCase("Admin")) {
            cardLayout.show(panelIsi, "FILM");
        } else {
            cardLayout.show(panelIsi, "TRANSAKSI");
        }

        // Aksi Tombol Menu
        btnFilm.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(panelIsi, "FILM");
            }
        });
        btnStudio.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(panelIsi, "STUDIO");
            }
        });

        btnJadwal.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(panelIsi, "JADWAL");
            }
        });

        btnTransaksi.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(panelIsi, "TRANSAKSI");
            }
        });

        btnRiwayat.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(panelIsi, "RIWAYAT");
            }
        });

        btnLogout.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new LoginFrame().setVisible(true);
                dispose();
            }
        });
    }
    private JPanel buatPanelSementara(String teks) {
        JPanel panel = new JPanel(new BorderLayout());
        JLabel label = new JLabel(teks, SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 16));
        panel.add(label, BorderLayout.CENTER);
        return panel;
    }

    public User getUserLogin() {
        return userLogin;
    }
}

