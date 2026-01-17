import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        JadwalManager manager = new JadwalManager();
        manager.loadFile();

        int pilih;
        do {
            System.out.println("\n╔════════════════════════════════════════╗");
            System.out.println("║   SISTEM JADWAL MAHASISWA (OOP Ver)   ║");
            System.out.println("╚════════════════════════════════════════╝");
            System.out.println("1. Tambah Jadwal Kuliah");
            System.out.println("2. Tambah Jadwal Organisasi");
            System.out.println("3. Tambah Jadwal Tugas");
            System.out.println("4. Lihat Semua Jadwal");
            System.out.println("5. Cari Jadwal (Tanggal)");
            System.out.println("6. Statistik Kegiatan");
            System.out.println("7. Reminder Hari Ini");
            System.out.println("8. Keluar");
            System.out.print("Pilih menu: ");

            pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {
                case 1: // Tambah Kuliah
                    System.out.println("\n--- Tambah Jadwal Kuliah ---");
                    System.out.print("Tanggal (dd-mm-yyyy): ");
                    String tgl1 = input.nextLine();
                    System.out.print("Waktu: ");
                    String waktu1 = input.nextLine();
                    System.out.print("Nama Kegiatan: ");
                    String nama1 = input.nextLine();
                    System.out.print("Mata Kuliah: ");
                    String mk = input.nextLine();
                    System.out.print("Ruangan: ");
                    String ruang = input.nextLine();

                    // POLIMORFISME: Membuat object Kuliah
                    KegiatanAkademik kuliah = new Kuliah(nama1, mk, ruang);
                    manager.tambahJadwal(tgl1, waktu1, kuliah);
                    break;

                case 2: // Tambah Organisasi
                    System.out.println("\n--- Tambah Jadwal Organisasi ---");
                    System.out.print("Tanggal (dd-mm-yyyy): ");
                    String tgl2 = input.nextLine();
                    System.out.print("Waktu: ");
                    String waktu2 = input.nextLine();
                    System.out.print("Nama Kegiatan: ");
                    String nama2 = input.nextLine();
                    System.out.print("Nama Organisasi: ");
                    String namaOrg = input.nextLine();
                    System.out.print("Lokasi: ");
                    String lokasi = input.nextLine();

                    // POLIMORFISME: Membuat object Organisasi
                    KegiatanAkademik org = new Organisasi(nama2, namaOrg, lokasi);
                    manager.tambahJadwal(tgl2, waktu2, org);
                    break;

                case 3: // Tambah Tugas
                    System.out.println("\n--- Tambah Jadwal Tugas ---");
                    System.out.print("Tanggal (dd-mm-yyyy): ");
                    String tgl3 = input.nextLine();
                    System.out.print("Waktu: ");
                    String waktu3 = input.nextLine();
                    System.out.print("Nama Tugas: ");
                    String nama3 = input.nextLine();
                    System.out.print("Deadline: ");
                    String deadline = input.nextLine();
                    System.out.print("Prioritas (Tinggi/Normal/Rendah): ");
                    String prioritas = input.nextLine();

                    // POLIMORFISME: Membuat object Tugas
                    KegiatanAkademik tugas = new Tugas(nama3, deadline, prioritas);
                    manager.tambahJadwal(tgl3, waktu3, tugas);
                    break;

                case 4: // Lihat Jadwal
                    manager.tampilkanJadwal();
                    break;

                case 5: // Cari Tanggal
                    System.out.print("Masukkan tanggal (dd-mm-yyyy): ");
                    manager.cariByTanggal(input.nextLine());
                    break;

                case 6: // Statistik
                    manager.statistikKegiatan();
                    break;

                case 7: // Reminder
                    System.out.print("Tanggal hari ini (dd-mm-yyyy): ");
                    manager.reminderHariIni(input.nextLine());
                    break;

                case 8:
                    System.out.println("\nTerima kasih telah menggunakan sistem!");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (pilih != 8);

        input.close();
    }
}