// PEWARISAN: Extends dari KegiatanAkademik
public class Tugas extends KegiatanAkademik {
    private String deadline;
    private String prioritas;

    public Tugas(String namaKegiatan, String deadline, String prioritas) {
        super(namaKegiatan, "Tugas");
        this.deadline = deadline;
        this.prioritas = prioritas;
    }

    // Constructor untuk backward compatibility
    public Tugas(String namaKegiatan) {
        this(namaKegiatan, "-", "Normal");
    }

    // POLIMORFISME: Override abstract method
    @Override
    public String getDetailKegiatan() {
        return "Deadline: " + deadline + ", Prioritas: " + prioritas;
    }

    // POLIMORFISME: Override method dari parent
    @Override
    public String getInfo() {
        String icon = prioritas.equalsIgnoreCase("Tinggi") ? "🔴" : "📝";
        return icon + " " + super.getInfo() + " - Due: " + deadline;
    }

    public String getDeadline() {
        return deadline;
    }

    public String getPrioritas() {
        return prioritas;
    }
}