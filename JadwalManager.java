import java.util.*;
import java.io.*;

public class JadwalManager {
    private ArrayList<Jadwal> daftarJadwal = new ArrayList<>();
    private int counter = 1;
    private final String FILE_NAME = "jadwal.txt";

    // POLIMORFISME: Method ini menerima KegiatanAkademik (bisa Kuliah/Organisasi/Tugas)
    public void tambahJadwal(String tanggal, String waktu, KegiatanAkademik kegiatan) {
        for (Jadwal j : daftarJadwal) {
            if (j.getTanggal().equals(tanggal) && j.getWaktu().equals(waktu)) {
                System.out.println("⚠ Jadwal bentrok dengan: "
                        + j.getKegiatan().getNamaKegiatan());
                return;
            }
        }
        Jadwal jadwal = new Jadwal(counter++, tanggal, waktu, kegiatan);
        daftarJadwal.add(jadwal);
        simpanKeFile();
        System.out.println("✓ Jadwal berhasil ditambahkan!");
    }

    // Overloaded method untuk backward compatibility
    public void tambahJadwal(String tanggal, String waktu, String nama, String jenis) {
        KegiatanAkademik kegiatan;

        // POLIMORFISME: Membuat object yang berbeda berdasarkan jenis
        switch (jenis.toLowerCase()) {
            case "kuliah":
                kegiatan = new Kuliah(nama);
                break;
            case "organisasi":
                kegiatan = new Organisasi(nama);
                break;
            case "tugas":
                kegiatan = new Tugas(nama);
                break;
            default:
                kegiatan = new Kuliah(nama); // default
        }

        tambahJadwal(tanggal, waktu, kegiatan);
    }

    public void tampilkanJadwal() {
        if (daftarJadwal.isEmpty()) {
            System.out.println("Belum ada jadwal.");
            return;
        }
        System.out.println("\n=== DAFTAR JADWAL ===");
        System.out.println("ID | Tanggal | Waktu | Kegiatan");
        System.out.println("-".repeat(60));

        // POLIMORFISME: Setiap kegiatan menampilkan info sesuai tipenya
        for (Jadwal j : daftarJadwal) {
            j.tampilkan();
        }
    }

    public void cariByTanggal(String tanggal) {
        boolean ditemukan = false;
        System.out.println("\n=== Jadwal Tanggal: " + tanggal + " ===");

        for (Jadwal j : daftarJadwal) {
            if (j.getTanggal().equals(tanggal)) {
                j.tampilkan();
                ditemukan = true;
            }
        }

        if (!ditemukan) {
            System.out.println("Tidak ada jadwal di tanggal tersebut.");
        }
    }

    public void statistikKegiatan() {
        int kuliah = 0, organisasi = 0, tugas = 0;

        // POLIMORFISME: instanceof untuk cek tipe object
        for (Jadwal j : daftarJadwal) {
            KegiatanAkademik k = j.getKegiatan();
            if (k instanceof Kuliah) {
                kuliah++;
            } else if (k instanceof Organisasi) {
                organisasi++;
            } else if (k instanceof Tugas) {
                tugas++;
            }
        }

        System.out.println("\n=== Statistik Kegiatan ===");
        System.out.println("Kuliah     : " + kuliah);
        System.out.println("Organisasi : " + organisasi);
        System.out.println("Tugas      : " + tugas);
        System.out.println("Total      : " + daftarJadwal.size());
    }

    private void simpanKeFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Jadwal j : daftarJadwal) {
                pw.println(j.getId() + "," + j.getTanggal() + "," + j.getWaktu()
                        + "," + j.getKegiatan().getNamaKegiatan()
                        + "," + j.getKegiatan().getJenisKegiatan());
            }
        } catch (IOException e) {
            System.out.println("Gagal menyimpan file: " + e.getMessage());
        }
    }

    public void loadFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (Scanner sc = new Scanner(file)) {
            while (sc.hasNextLine()) {
                String[] d = sc.nextLine().split(",");

                // POLIMORFISME: Membuat object sesuai jenis
                KegiatanAkademik k;
                switch (d[4].toLowerCase()) {
                    case "kuliah":
                        k = new Kuliah(d[3]);
                        break;
                    case "organisasi":
                        k = new Organisasi(d[3]);
                        break;
                    case "tugas":
                        k = new Tugas(d[3]);
                        break;
                    default:
                        k = new Kuliah(d[3]);
                }

                daftarJadwal.add(new Jadwal(
                        Integer.parseInt(d[0]), d[1], d[2], k));
                counter = Math.max(counter, Integer.parseInt(d[0]) + 1);
            }
        } catch (Exception e) {
            System.out.println("Gagal membaca file: " + e.getMessage());
        }
    }

    public void reminderHariIni(String tanggal) {
        System.out.println("\n📢 Reminder Jadwal Hari Ini (" + tanggal + "):");
        boolean ada = false;

        // POLIMORFISME: Memanggil getInfo() yang berbeda untuk tiap tipe
        for (Jadwal j : daftarJadwal) {
            if (j.getTanggal().equals(tanggal)) {
                System.out.println("• " + j.getWaktu() + " - "
                        + j.getKegiatan().getInfo());
                ada = true;
            }
        }

        if (!ada) {
            System.out.println("Tidak ada jadwal hari ini.");
        }
    }

    public ArrayList<Jadwal> getDaftarJadwal() {
        return daftarJadwal;
    }

    public String getStatistikString() {
        int kuliah = 0, organisasi = 0, tugas = 0;

        for (Jadwal j : daftarJadwal) {
            KegiatanAkademik k = j.getKegiatan();
            if (k instanceof Kuliah) kuliah++;
            else if (k instanceof Organisasi) organisasi++;
            else if (k instanceof Tugas) tugas++;
        }

        return "Kuliah     : " + kuliah +
                "\nOrganisasi : " + organisasi +
                "\nTugas      : " + tugas +
                "\nTotal      : " + daftarJadwal.size();
    }

    public String getReminderString(String tanggal) {
        StringBuilder sb = new StringBuilder("Jadwal Hari Ini (" + tanggal + "):\n\n");
        boolean ada = false;

        for (Jadwal j : daftarJadwal) {
            if (j.getTanggal().equals(tanggal)) {
                sb.append(j.getWaktu()).append(" - ")
                        .append(j.getKegiatan().getInfo()).append("\n");
                ada = true;
            }
        }

        if (!ada) {
            sb.append("Tidak ada jadwal hari ini.");
        }

        return sb.toString();
    }
}