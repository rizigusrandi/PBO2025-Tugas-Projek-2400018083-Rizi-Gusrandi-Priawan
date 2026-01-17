// PEWARISAN: Extends dari KegiatanAkademik
public class Organisasi extends KegiatanAkademik {
    private String namaOrganisasi;
    private String lokasi;

    public Organisasi(String namaKegiatan, String namaOrganisasi, String lokasi) {
        super(namaKegiatan, "Organisasi");
        this.namaOrganisasi = namaOrganisasi;
        this.lokasi = lokasi;
    }

    // Constructor untuk backward compatibility
    public Organisasi(String namaKegiatan) {
        this(namaKegiatan, "-", "-");
    }

    // POLIMORFISME: Override abstract method
    @Override
    public String getDetailKegiatan() {
        return "Organisasi: " + namaOrganisasi + ", Lokasi: " + lokasi;
    }

    // POLIMORFISME: Override method dari parent
    @Override
    public String getInfo() {
        return "👥 " + super.getInfo() + " - " + namaOrganisasi;
    }

    public String getNamaOrganisasi() {
        return namaOrganisasi;
    }

    public String getLokasi() {
        return lokasi;
    }
}