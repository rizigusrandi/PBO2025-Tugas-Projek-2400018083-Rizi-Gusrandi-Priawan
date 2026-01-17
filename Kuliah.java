// PEWARISAN: Extends dari KegiatanAkademik
public class Kuliah extends KegiatanAkademik {
    private String mataKuliah;
    private String ruangan;

    public Kuliah(String namaKegiatan, String mataKuliah, String ruangan) {
        super(namaKegiatan, "Kuliah");
        this.mataKuliah = mataKuliah;
        this.ruangan = ruangan;
    }

    // Constructor untuk backward compatibility
    public Kuliah(String namaKegiatan) {
        this(namaKegiatan, "-", "-");
    }

    // POLIMORFISME: Override abstract method
    @Override
    public String getDetailKegiatan() {
        return "Mata Kuliah: " + mataKuliah + ", Ruangan: " + ruangan;
    }

    // POLIMORFISME: Override method dari parent
    @Override
    public String getInfo() {
        return "📚 " + super.getInfo() + " - " + mataKuliah;
    }

    public String getMataKuliah() {
        return mataKuliah;
    }

    public String getRuangan() {
        return ruangan;
    }
}