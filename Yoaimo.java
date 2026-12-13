package  Jframe.newewe;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Yoaimo extends JFrame implements ActionListener {

    JLabel judul = new JLabel("PROGRAM SAPA", JLabel.CENTER);
    JLabel status = new JLabel("Masukkan nama lalu klik Sapa.", JLabel.CENTER);
    JLabel labelNama = new JLabel("Nama kamu:");
    JTextField isiNama = new JTextField(15);
    JButton tombolSapa = new JButton("Sapa");
    JButton tombolReset = new JButton("Reset");

    public Yoaimo() {
        setTitle("PROGRAM SAPA");
        setSize(400, 180);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        getContentPane().setLayout(new BorderLayout());

        JPanel panelTengah = new JPanel();
        panelTengah.setLayout(new GridLayout(2, 2, 3, 3));
        panelTengah.add(labelNama);
        panelTengah.add(isiNama);
        panelTengah.add(tombolSapa);
        panelTengah.add(tombolReset);

        getContentPane().add(judul, BorderLayout.NORTH);
        getContentPane().add(panelTengah, BorderLayout.CENTER);
        getContentPane().add(status, BorderLayout.SOUTH);

        tombolSapa.addActionListener(this);
        tombolReset.addActionListener(this);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == tombolSapa) {
            String nama = isiNama.getText().trim();

            if (nama.equals("")) {
                status.setText("Nama tidak boleh kosong!");
            } else {
                status.setText("Masukkan nama lalu klik Sapa.");
                JOptionPane.showMessageDialog(this, "Halo, " + nama + "! Selamat belajar Java GUI.");
            }
        }

        if (e.getSource() == tombolReset) {
            isiNama.setText("");
            status.setText("Masukkan nama lalu klik Sapa.");
        }
    }

    static void main(String[] args) {
        Yoaimo app = new Yoaimo();
        app.setVisible(true);
    }
}