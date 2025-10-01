package pertemuan5;

import java.text.DecimalFormat;
import java.util.Scanner;

public class KriteriaGemuk {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("0.00");

        System.out.print("Masukkan Berat Badan(kg) : ");
        double berat = input.nextDouble();
        System.out.print("Masukkan Tinggi Badan(cm): ");
        double tinggi = input.nextDouble();

        tinggi = tinggi / 100;
        double imt = berat / (tinggi * tinggi);

        String Kriteria;
        if (imt < 18.4){
            Kriteria = "Berat Badan Kurang";
        } else if (imt >= 18.5 && imt <= 24.9){
            Kriteria = "Berat Badan Ideal";
        } else if (imt >= 25 && imt <= 29.9){
            Kriteria = "Berat Badan Lebih";
        } else if (imt >= 30 && imt <= 39.9){
            Kriteria = "Gemuk";
        } else {
            Kriteria = "Sangat Gemuk";
        }

        System.out.println("\nIMT anda adalah " + df.format(imt));
        System.out.println("Kriteria: " + Kriteria);

        System.out.println("\n============ Tabel Indeks Massa Tubuh ============");
        System.out.println("+----------------------+---------------------------+");
        System.out.println("|       Nilai IMT     |          Keterangan       |");
        System.out.println("+----------------------+---------------------------+");
        System.out.println("| Kurang dari 18.4    | Berat Badan Kurang        |");
        System.out.println("| 18.5 - 24.9         | Berat Badan Ideal         |");
        System.out.println("| 25.0 - 29.9         | Berat Badan Lebih         |");
        System.out.println("| 30.0 - 39.9         | Gemuk                     |");
        System.out.println("| 40.0 ke atas        | Sangat Gemuk              |");
        System.out.println("+----------------------+---------------------------+");
    }
}
