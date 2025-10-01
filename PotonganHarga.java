package pertemuan5;

import java.text.DecimalFormat;
import java.util.Scanner;

public class PotonganHarga {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("#,###");

        //Input total
        System.out.print("Masukkan total pembelian = Rp");
        double totalPembelian = input.nextDouble();

        double potongan;
        double totalBayar;

        //Menentukan potongan
        if (totalPembelian < 50000) {
            potongan = 0.05 * totalPembelian; //5% potongan
        } else {
            potongan = 0.20 * totalPembelian; //20% potongan
        }

        //Hitung jumlah yang harus dibayar
        totalBayar = totalPembelian - potongan;

        //Output
        System.out.println("\n==== Hasil Perhitungan ====");
        System.out.println("Total pembelian = Rp" + df.format(totalPembelian));
        System.out.println("Besarnya potongan Rp" + df.format(potongan));
        System.out.println("Jumlah yang harus dibayar Rp" + df.format(totalBayar));
    }
}

