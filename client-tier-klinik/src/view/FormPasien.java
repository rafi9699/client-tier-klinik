package view;

import controller.PasienController;
import model.Pasien;

import javax.swing.*;

public class FormPasien extends JFrame {

    public FormPasien() {
        setTitle("Form Pasien Klinik");
        setSize(300, 250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JTextField tfNama = new JTextField();
        JTextField tfUmur = new JTextField();
        JTextArea taKeluhan = new JTextArea();
        JButton btnSimpan = new JButton("Simpan");

        PasienController controller = new PasienController();

        btnSimpan.addActionListener(e -> {
            Pasien p = new Pasien(
                tfNama.getText(),
                Integer.parseInt(tfUmur.getText()),
                taKeluhan.getText()
            );
            controller.simpan(p);
        });

        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));
        add(new JLabel("Nama"));
        add(tfNama);
        add(new JLabel("Umur"));
        add(tfUmur);
        add(new JLabel("Keluhan"));
        add(taKeluhan);
        add(btnSimpan);

        setVisible(true);
    }

    public static void main(String[] args) {
        new FormPasien();
    }
}
