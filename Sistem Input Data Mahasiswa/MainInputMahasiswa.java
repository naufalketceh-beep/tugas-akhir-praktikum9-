
import java.util.Scanner;

public class MainInputMahasiswa {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        ValidatorMahasiswa validator = new ValidatorMahasiswa();

        Mahasiswa m = null;

        System.out.println("=== INPUT DATA MAHASISWA ===");

        while (m == null) {
            try {
                System.out.print("Masukkan NIM: ");
                String nim = input.nextLine();

                System.out.print("Masukkan Nama: ");
                String nama = input.nextLine();

                System.out.print("Masukkan Usia: ");
                int usia = Integer.parseInt(input.nextLine());

                System.out.print("Masukkan Jurusan (SI/TI/SK/MI/KA): ");
                String jurusan = input.nextLine();

                Mahasiswa mahasiswa = new Mahasiswa(
                    nim, nama, usia, jurusan
                );

                validator.validasi(mahasiswa);

                m = mahasiswa;

                System.out.println("\nData mahasiswa berhasil disimpan!");

            } catch (NIMFormatException e) {
                System.out.println("Error NIM: " + e.getMessage());
                System.out.println("Silakan input ulang!\n");

            } catch (UsiaTidakValidException e) {
                System.out.println("Error Usia: " + e.getMessage());
                System.out.println("Silakan input ulang!\n");

            } catch (JurusanNotFoundException e) {
                System.out.println("Error Jurusan: " + e.getMessage());
                System.out.println("Silakan input ulang!\n");

            } catch (NumberFormatException e) {
                System.out.println("Error: Usia harus berupa angka!");
                System.out.println("Silakan input ulang!\n");
            }
        }

        System.out.println("\n=== DATA MAHASISWA ===");
        System.out.println("NIM     : " + m.getNim());
        System.out.println("Nama    : " + m.getNama());
        System.out.println("Usia    : " + m.getUsia());
        System.out.println("Jurusan : " + m.getJurusan());

        input.close();
    }
}
