import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MainGUI extends JFrame {

    private JadwalManager manager = new JadwalManager();
    private DefaultTableModel tableModel;
    private JTable table;

    private JTextField tfTanggal, tfWaktu, tfNama, tfExtra1, tfExtra2;
    private JComboBox<String> cbJenis;
    private JLabel lblExtra1, lblExtra2;

    public MainGUI() {
        setTitle("Sistem Pengelolaan Jadwal Mahasiswa (OOP Version)");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        manager.loadFile();

        // ===== FORM INPUT =====
        JPanel formPanel = new JPanel(new GridLayout(7, 2, 5, 5));

        tfTanggal = new JTextField();
        tfWaktu = new JTextField();
        tfNama = new JTextField();
        cbJenis = new JComboBox<>(new String[]{"Kuliah", "Organisasi", "Tugas"});

        tfExtra1 = new JTextField();
        tfExtra2 = new JTextField();
        lblExtra1 = new JLabel("Mata Kuliah");
        lblExtra2 = new JLabel("Ruangan");

        formPanel.add(new JLabel("Tanggal (dd-mm-yyyy)"));
        formPanel.add(tfTanggal);
        formPanel.add(new JLabel("Waktu"));
        formPanel.add(tfWaktu);
        formPanel.add(new JLabel("Nama Kegiatan"));
        formPanel.add(tfNama);
        formPanel.add(new JLabel("Jenis"));
        formPanel.add(cbJenis);
        formPanel.add(lblExtra1);
        formPanel.add(tfExtra1);
        formPanel.add(lblExtra2);
        formPanel.add(tfExtra2);

        JButton btnTambah = new JButton("Tambah Jadwal");
        JButton btnCari = new JButton("Cari Tanggal");

        formPanel.add(btnTambah);
        formPanel.add(btnCari);

        // ===== TABLE =====
        tableModel = new DefaultTableModel(
                new String[]{"ID", "Tanggal", "Waktu", "Kegiatan", "Jenis", "Detail"}, 0);
        table = new JTable(tableModel);
        table.getColumnModel().getColumn(5).setPreferredWidth(200);

        JScrollPane scrollPane = new JScrollPane(table);

        // ===== BUTTON BAWAH =====
        JButton btnRefresh = new JButton("Refresh");
        JButton btnStatistik = new JButton("Statistik");
        JButton btnReminder = new JButton("Reminder Hari Ini");

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(btnRefresh);
        bottomPanel.add(btnStatistik);
        bottomPanel.add(btnReminder);

        // ===== LAYOUT =====
        add(formPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        // ===== ACTION =====
        btnTambah.addActionListener(e -> tambahJadwal());
        btnRefresh.addActionListener(e -> loadTable());
        btnCari.addActionListener(e -> cariTanggal());
        btnStatistik.addActionListener(e -> statistik());
        btnReminder.addActionListener(e -> reminder());

        // Update label saat jenis berubah
        cbJenis.addActionListener(e -> updateLabels());

        loadTable();
    }

    // Update label sesuai jenis kegiatan
    private void updateLabels() {
        String jenis = cbJenis.getSelectedItem().toString();

        switch (jenis) {
            case "Kuliah":
                lblExtra1.setText("Mata Kuliah");
                lblExtra2.setText("Ruangan");
                break;
            case "Organisasi":
                lblExtra1.setText("Nama Organisasi");
                lblExtra2.setText("Lokasi");
                break;
            case "Tugas":
                lblExtra1.setText("Deadline");
                lblExtra2.setText("Prioritas");
                break;
        }
    }

    // POLIMORFISME: Membuat object berbeda berdasarkan jenis
    private void tambahJadwal() {
        String tanggal = tfTanggal.getText();
        String waktu = tfWaktu.getText();
        String nama = tfNama.getText();
        String jenis = cbJenis.getSelectedItem().toString();
        String extra1 = tfExtra1.getText();
        String extra2 = tfExtra2.getText();

        if (tanggal.isEmpty() || waktu.isEmpty() || nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Semua field harus diisi!",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        KegiatanAkademik kegiatan;

        // POLIMORFISME: Membuat object sesuai jenis
        switch (jenis) {
            case "Kuliah":
                kegiatan = new Kuliah(nama, extra1, extra2);
                break;
            case "Organisasi":
                kegiatan = new Organisasi(nama, extra1, extra2);
                break;
            case "Tugas":
                kegiatan = new Tugas(nama, extra1, extra2);
                break;
            default:
                kegiatan = new Kuliah(nama);
        }

        manager.tambahJadwal(tanggal, waktu, kegiatan);
        loadTable();
        clearForm();
    }

    private void clearForm() {
        tfTanggal.setText("");
        tfWaktu.setText("");
        tfNama.setText("");
        tfExtra1.setText("");
        tfExtra2.setText("");
    }

    private void loadTable() {
        tableModel.setRowCount(0);

        // POLIMORFISME: getDetailKegiatan() berbeda untuk tiap tipe
        for (Jadwal j : manager.getDaftarJadwal()) {
            tableModel.addRow(new Object[]{
                    j.getId(),
                    j.getTanggal(),
                    j.getWaktu(),
                    j.getKegiatan().getNamaKegiatan(),
                    j.getKegiatan().getJenisKegiatan(),
                    j.getKegiatan().getDetailKegiatan() // Polymorphic call
            });
        }
    }

    private void cariTanggal() {
        String tgl = JOptionPane.showInputDialog(this, "Masukkan Tanggal (dd-mm-yyyy):");
        if (tgl == null || tgl.isEmpty()) return;

        tableModel.setRowCount(0);
        boolean found = false;

        for (Jadwal j : manager.getDaftarJadwal()) {
            if (j.getTanggal().equals(tgl)) {
                tableModel.addRow(new Object[]{
                        j.getId(),
                        j.getTanggal(),
                        j.getWaktu(),
                        j.getKegiatan().getNamaKegiatan(),
                        j.getKegiatan().getJenisKegiatan(),
                        j.getKegiatan().getDetailKegiatan()
                });
                found = true;
            }
        }

        if (!found) {
            JOptionPane.showMessageDialog(this, "Tidak ada jadwal pada tanggal tersebut!",
                    "Info", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void statistik() {
        String hasil = manager.getStatistikString();
        JOptionPane.showMessageDialog(this, hasil, "Statistik Kegiatan",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void reminder() {
        String tgl = JOptionPane.showInputDialog(this, "Tanggal hari ini (dd-mm-yyyy):");
        if (tgl == null || tgl.isEmpty()) return;

        String hasil = manager.getReminderString(tgl);
        JOptionPane.showMessageDialog(this, hasil, "Reminder",
                JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new MainGUI().setVisible(true);
        });
    }
}