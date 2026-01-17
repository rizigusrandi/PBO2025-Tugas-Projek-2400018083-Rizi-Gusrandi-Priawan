// ENKAPSULASI: Private attributes dengan getter methods
public class Jadwal {
    private int id;
    private String tanggal;
    private String waktu;
    private KegiatanAkademik kegiatan; // POLIMORFISME: Menggunakan parent class

    public Jadwal(int id, String tanggal, String waktu, KegiatanAkademik kegiatan) {
        this.id = id;
        this.tanggal = tanggal;
        this.waktu = waktu;
        this.kegiatan = kegiatan;
    }

    // ENKAPSULASI: Getter methods
    public int getId() {
        return id;
    }

    public String getTanggal() {
        return tanggal;
    }

    public String getWaktu() {
        return waktu;
    }

    public KegiatanAkademik getKegiatan() {
        return kegiatan;
    }

    // POLIMORFISME: Method ini akan memanggil getInfo() yang berbeda
    // tergantung tipe kegiatan (Kuliah, Organisasi, atau Tugas)
    public void tampilkan() {
        System.out.println(id + " | " + tanggal + " | " + waktu + " | "
                + kegiatan.getInfo());
    }

    // Menampilkan detail lengkap dengan polymorphic behavior
    public void tampilkanDetail() {
        System.out.println("ID: " + id);
        System.out.println("Tanggal: " + tanggal);
        System.out.println("Waktu: " + waktu);
        System.out.println("Kegiatan: " + kegiatan.getNamaKegiatan());
        System.out.println("Jenis: " + kegiatan.getJenisKegiatan());
        System.out.println("Detail: " + kegiatan.getDetailKegiatan());
    }
}