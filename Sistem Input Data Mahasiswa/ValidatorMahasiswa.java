
public class ValidatorMahasiswa {

    public void validasi(Mahasiswa m)
            throws NIMFormatException,
                   UsiaTidakValidException,
                   JurusanNotFoundException {

        // Validasi NIM
        if (!m.getNim().matches("\\d{10}")) {
            throw new NIMFormatException(
                "NIM harus terdiri dari 10 digit angka!"
            );
        }

        // Validasi usia
        if (m.getUsia() < 17 || m.getUsia() > 40) {
            throw new UsiaTidakValidException(
                "Usia harus antara 17 sampai 40 tahun!"
            );
        }

        // Validasi jurusan
        String[] daftarJurusan = {"SI", "TI", "SK", "MI", "KA"};

        boolean ditemukan = false;

        for (String jurusan : daftarJurusan) {
            if (jurusan.equalsIgnoreCase(m.getJurusan())) {
                ditemukan = true;
                break;
            }
        }

        if (!ditemukan) {
            throw new JurusanNotFoundException(
                "Jurusan tidak ditemukan! Pilih SI, TI, SK, MI, atau KA."
            );
        }
    }
}
