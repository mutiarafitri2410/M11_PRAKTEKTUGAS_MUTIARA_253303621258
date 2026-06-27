import javax.swing.*;
import java.awt.*;

public class LoginScreen {

    public static void main(String[] args) {

        // Membuat JFrame
        JFrame frame = new JFrame("Sistem Login Rahasia");
        frame.setSize(350, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Membuat JPanel dengan GridLayout 3 baris, 2 kolom
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 2));

        // Membuat komponen
        JLabel lblUsername = new JLabel("Username:");
        JTextField txtUsername = new JTextField();

        JLabel lblPassword = new JLabel("Password:");
        JTextField txtPassword = new JTextField();

        JLabel lblKosong = new JLabel("");

        JButton btnLogin = new JButton("Login");

        // Menambahkan komponen ke panel
        panel.add(lblUsername);
        panel.add(txtUsername);

        panel.add(lblPassword);
        panel.add(txtPassword);

        panel.add(lblKosong);
        panel.add(btnLogin);

        // Event Listener menggunakan Lambda Expression
        btnLogin.addActionListener(e -> {

            // Mengambil teks dari TextField
            String username = txtUsername.getText();
            String password = txtPassword.getText();

            // Jika username adalah "admin" DAN password adalah "12345",
            // maka login berhasil dan menampilkan pesan sukses.
            // Jika salah satu atau keduanya salah,
            // maka akan menampilkan pesan login gagal.
            if (username.equals("admin") && password.equals("12345")) {
                JOptionPane.showMessageDialog(frame,
                        "Login Berhasil! Selamat Datang!");
            } else {
                JOptionPane.showMessageDialog(frame,
                        "Login Gagal! Periksa kembali data Anda!");
            }
        });

        // Menambahkan panel ke frame
        frame.add(panel);

        // Menampilkan JFrame
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}