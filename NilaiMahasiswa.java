package pertemuan5;
import java.util.Scanner;

public class NilaiMahasiswa {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        //Input Data
        System.out.print("NPM Mahasiswa     : ");
        String npm = input.nextLine();
        System.out.print("Nama Mahasiswa    : ");
        String nama = input.nextLine();
        System.out.print("Nilai Kehadiran   : ");
        double absen = input.nextInt();
        System.out.print("Nilai Tugas       : ");
        double tugas = input.nextInt();
        System.out.print("Nilai UTS         : ");
        double uts = input.nextInt();
        System.out.print("Nilai UAS         : ");
        double uas = input.nextInt();

        //Nilai Akhir
        double nilaiAkhir = (0.10 * absen) + (0.20 *  tugas) + (0.30 * uts) +  (0.40 * uas);

        //Grade dan Keterangan
        char grade;
        String keterangan;

        if (nilaiAkhir >= 76 && nilaiAkhir <= 100) {
            grade = 'A';
            keterangan = "ISTIMEWA";
        } else if (nilaiAkhir >= 66){
            grade = 'B';
            keterangan = "BAIK";
        } else if (nilaiAkhir >= 56){
            grade = 'C';
            keterangan = "CUKUP";
        } else if (nilaiAkhir >= 46){
            grade = 'D';
            keterangan = "KURANG";
        } else {
            grade = 'E';
            keterangan = "KURANG SEKALI";
        }

        //Output
        System.out.println("\n====Hasil Nilai Mahasiswa====");
        System.out.println("NPM Mahasiswa   : " + npm);
        System.out.println("Nama Mahasiswa  : " + nama);
        System.out.println("Nilai Rata-rata : " + nilaiAkhir);
        System.out.println("Grade           : " + grade);
        System.out.println("Keterangan      : " + keterangan);
    }
}
