import java.util.Scanner;

public class cm1_04 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // masukkan identitas
        System.out.println("=== penentuan kelulusan mahasiswa ===");
        System.out.print("nama mahasiswa =");
        String nama = input.nextLine();
        System.out.print("nim mahasiswa =");
        String nim = input.nextLine();

        // masukkan nilai mata kuliah 1
        System.out.println("\n masukkan nilai mata kuliah algoritma pemrograman:");
        System.out.print("Nilai UTS: ");
        double uts1 = input.nextDouble();
        System.out.print("Nilai UAS: ");
        double uas1 = input.nextDouble();
        System.out.print("Nilai Tugas: ");
        double tugas1 = input.nextDouble();

        // masukkan nilai mata kuliah 2
        System.out.println("\nMasukkan nilai mata kuliah Struktur Data:");
        System.out.print("Nilai UTS: ");
        double uts2 = input.nextDouble();
        System.out.print("Nilai UAS: ");
        double uas2 = input.nextDouble();
        System.out.print("Nilai Tugas: ");
        double tugas2 = input.nextDouble();

        // Hitung nilai akhir  mata kuliah
        double nilaiAkhirAlgo = (uts1 * 0.3) + (uas1 * 0.4) + (tugas1 * 0.3);
        double nilaiAkhirSD = (uts2 * 0.3) + (uas2 * 0.4) + (tugas2 * 0.3);

        // Tentukan nilai tiap mata kuliah
        String nilai1, nilai2;

        if (nilaiAkhirAlgo >= 80) {
            nilai1 = "A";
        } else if (nilaiAkhirAlgo >= 70) {
            nilai1 = "B";
        } else if (nilaiAkhirAlgo >= 60) {
            nilai1 = "C";
        } else if (nilaiAkhirAlgo >= 50) {
            nilai1 = "D";
        } else {
            nilai1 = "E";
        }

        if (nilaiAkhirSD >= 80) {
            nilai2 = "A";
        } else if (nilaiAkhirSD >= 70) {
            nilai2 = "B";
        } else if (nilaiAkhirSD >= 60) {
            nilai2 = "C";
        } else if (nilaiAkhirSD >= 50) {
            nilai2 = "D";
        } else {
            nilai2 = "E";
        }

        // Tentukan status kelulusan tiap mata kuliah
        String statusAlgo = (nilaiAkhirAlgo >= 60) ? "LULUS" : "TIDAK LULUS";
        String statusSD = (nilaiAkhirSD >= 60) ? "LULUS" : "TIDAK LULUS";

        //  Status Kelulusan Semester 
        String statusSemester;
        double rataRata = (nilaiAkhirAlgo + nilaiAkhirSD) / 2;

        if (statusAlgo.equals("LULUS") && statusSD.equals("LULUS")) {
            if (rataRata >= 70) {
                statusSemester = "LULUS";
            } else {
                statusSemester = "TIDAK LULUS";
            }
        } else {
            statusSemester = "TIDAK LULUS";
        }

        // ===== OUTPUT =====
        System.out.println("\n nama mahasiswa: " + nama);
        System.out.println("nim mahasiswa: " + nim);
        System.out.println("\n === HASIL PENILAIAN ===");
        System.out.println("mata kuliah: algoritma dan struktur data ");
        System.out.println("nilai kahir: " + nilaiAkhirAlgo);
        System.out.println("grade: " + nilai1);
        System.out.println("status: " + statusAlgo);

        System.out.println("\n mata kuliah: struktur data");
        System.out.println("nilai akhir: " + nilaiAkhirSD);
        System.out.println("grade: " + nilai2);
        System.out.println("Status: " + statusSD);

        System.out.println("\n rata rata nilai akhir: " + rataRata);
        System.out.println("status kelulusan semester: " + statusSemester);

        input.close();
    }
}
