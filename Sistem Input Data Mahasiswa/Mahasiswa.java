
public class Mahasiswa {
    private String nim;
    private String nama;
    private int usia;
    private String jurusan;

    public Mahasiswa(String nim, String nama, int usia, String jurusan) {
        this.nim = nim;
        this.nama = nama;
        this.usia = usia;
        this.jurusan = jurusan;
    }

    public String getNim() {
        return nim;
    }

    public String getNama() {
        return nama;
    }

    public int getUsia() {
        return usia;
    }

    public String getJurusan() {
        return jurusan;
    }
}
