import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FormDaftarUlang extends JFrame {

    private JTextField txtNama, txtTanggalLahir, txtNoPendaftaran, txtNoTelp, txtEmail;
    private JTextArea txtAreaAlamat;
    private JButton btnSubmit;

    public FormDaftarUlang() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        setTitle("Form Daftar Ulang Mahasiswa Baru");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 500);
        setLocationRelativeTo(null); 
        setLayout(new BorderLayout(10, 10));

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20)); // Padding: Atas, Kiri, Bawah, Kanan
        mainPanel.setBackground(new Color(230, 235, 245)); // Warna background kreatif (biru muda)

        JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 15));
        formPanel.setOpaque(false);

        txtNama = new JTextField();
        txtTanggalLahir = new JTextField();
        txtNoPendaftaran = new JTextField();
        txtNoTelp = new JTextField();
        txtEmail = new JTextField();
        
        txtAreaAlamat = new JTextArea(4, 20);
        txtAreaAlamat.setLineWrap(true);
        txtAreaAlamat.setWrapStyleWord(true);
        JScrollPane scrollAlamat = new JScrollPane(txtAreaAlamat);

        formPanel.add(new JLabel("Nama Lengkap"));
        formPanel.add(txtNama);

        formPanel.add(new JLabel("Tanggal Lahir"));
        formPanel.add(txtTanggalLahir);

        formPanel.add(new JLabel("Nomor Pendaftaran"));
        formPanel.add(txtNoPendaftaran);

        formPanel.add(new JLabel("No. Telp"));
        formPanel.add(txtNoTelp);

        formPanel.add(new JLabel("Alamat"));
        formPanel.add(scrollAlamat);

        formPanel.add(new JLabel("E-mail"));
        formPanel.add(txtEmail);

        // Panel untuk tombol submit
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setOpaque(false);
        btnSubmit = new JButton("Submit");
        btnSubmit.setCursor(new Cursor(Cursor.HAND_CURSOR));
        buttonPanel.add(btnSubmit);

        // Menambahkan panel ke frame utama
        mainPanel.add(formPanel);
        mainPanel.add(Box.createVerticalStrut(20)); // Spasi kosong
        mainPanel.add(buttonPanel);

        add(mainPanel, BorderLayout.CENTER);

        // Menambahkan event listener pada tombol submit
        btnSubmit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                prosesSubmit();
            }
        });
    }

    private void prosesSubmit() {
        if (txtNama.getText().trim().isEmpty() || 
            txtTanggalLahir.getText().trim().isEmpty() || 
            txtNoPendaftaran.getText().trim().isEmpty() || 
            txtNoTelp.getText().trim().isEmpty() || 
            txtAreaAlamat.getText().trim().isEmpty() || 
            txtEmail.getText().trim().isEmpty()) {
            
            JOptionPane.showMessageDialog(this, 
                    "Semua kolom harus terisi!", 
                    "Peringatan", 
                    JOptionPane.WARNING_MESSAGE);
        } else {
            int konfirmasi = JOptionPane.showConfirmDialog(this, 
                    "Apakah anda yakin data yang Anda isi sudah benar?", 
                    "Konfirmasi Data", 
                    JOptionPane.OK_CANCEL_OPTION, 
                    JOptionPane.QUESTION_MESSAGE);

            if (konfirmasi == JOptionPane.OK_OPTION) {
                tampilkanJendelaData();
            }
        }
    }

    private void tampilkanJendelaData() {
        JFrame frameData = new JFrame("Data Mahasiswa");
        frameData.setSize(400, 300);
        frameData.setLocationRelativeTo(this);
        frameData.setLayout(new BorderLayout());

        JPanel panelData = new JPanel();
        panelData.setBorder(new EmptyBorder(15, 15, 15, 15));
        panelData.setLayout(new BorderLayout());

        String formatData = "Nama\t\t: " + txtNama.getText() + "\n"
                          + "Tanggal Lahir\t: " + txtTanggalLahir.getText() + "\n"
                          + "No.Pendaftaran\t: " + txtNoPendaftaran.getText() + "\n"
                          + "No.Telp\t\t: " + txtNoTelp.getText() + "\n"
                          + "Alamat\t\t: " + txtAreaAlamat.getText() + "\n"
                          + "E-mail\t\t: " + txtEmail.getText();

        JTextArea txtDisplay = new JTextArea(formatData);
        txtDisplay.setEditable(false); // Agar data tidak bisa diedit lagi
        txtDisplay.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        txtDisplay.setMargin(new Insets(10, 10, 10, 10));
        
        // Font monospaced agar perataan titik dua (:) lebih rapi
        txtDisplay.setFont(new Font("Monospaced", Font.PLAIN, 12)); 

        panelData.add(txtDisplay, BorderLayout.CENTER);
        frameData.add(panelData);
        frameData.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new FormDaftarUlang().setVisible(true);
            }
        });
    }
}