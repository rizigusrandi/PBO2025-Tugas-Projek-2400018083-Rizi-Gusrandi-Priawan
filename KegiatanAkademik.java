// PEWARISAN: Abstract class sebagai parent
public abstract class KegiatanAkademik {
    protected String namaKegiatan;
    protected String jenisKegiatan;

    public KegiatanAkademik(String namaKegiatan, String jenisKegiatan) {
        this.namaKegiatan = namaKegiatan;
        this.jenisKegiatan = jenisKegiatan;
    }

    // ENKAPSULASI: Getter methods
    public String getNamaKegiatan() {
        return namaKegiatan;
    }

    public String getJenisKegiatan() {
        return jenisKegiatan;
    }

    // POLIMORFISME: Abstract method yang akan di-override
    public abstract String getDetailKegiatan();

    // POLIMORFISME: Method yang bisa di-override
    public String getInfo() {
        return namaKegiatan + " (" + jenisKegiatan + ")";
    }
}