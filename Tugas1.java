import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;

public class Tugas1 {

    public static void main(String[] args) {
        // Deklarasi Variabel
        Scanner input = new Scanner(System.in);
        String golongan;
        int jamLembur;
        double gajiPokok = 0.0;
        double persenLembur = 0.0;
        double gajiLembur;
        double totalPenghasilan;

        // untuk format uang dalam Rupiah (Indonesia)
        NumberFormat rupiahFormat = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));

        // Input Data
        System.out.print("Masukkan Golongan Karyawan (A/B/C): ");
        golongan = input.next().toUpperCase();
        System.out.print("Masukkan Jumlah Jam Lembur (Jam): ");
        jamLembur = input.nextInt();
        System.out.println("----------------------------------------");

        // Tentukan Gaji Pokok Berdasarkan Golongan
        if (golongan.equals("A")) {
            gajiPokok = 5000000.0;
        } else if (golongan.equals("B")) {
            gajiPokok = 6500000.0;
        } else if (golongan.equals("C")) {
            gajiPokok = 9500000.0;
        } else {
            System.out.println(" ERROR: Golongan tidak valid. Gaji pokok dihitung Rp 0.");
            gajiPokok = 0.0;
        }

        // Tentukan Persentase Gaji Lembur Berdasarkan Jam Lembur
        if (jamLembur == 0) {
            persenLembur = 0.0;
        } else if (jamLembur == 1) {
            persenLembur = 0.30;
        } else if (jamLembur == 2) {
            persenLembur = 0.32;
        } else if (jamLembur == 3) {
            persenLembur = 0.34;
        } else if (jamLembur == 4) {
            persenLembur = 0.36;
        } else if (jamLembur >= 5) {
            persenLembur = 0.38;
        } else {
            persenLembur = 0.0;
        }

        // Hitung Gaji Lembur
        gajiLembur = persenLembur * gajiPokok;

        // Hitung Total Penghasilan
        totalPenghasilan = gajiPokok + gajiLembur;

        // Output Hasil
        System.out.println("Hasil Perhitungan:");
        System.out.println("   Gaji Pokok Karyawan Golongan " + golongan + ": " + rupiahFormat.format(gajiPokok));
        System.out.println("   Persentase Lembur (" + jamLembur + " Jam): " + Math.round(persenLembur * 100) + "%");
        System.out.println("   Total Gaji Lembur: " + rupiahFormat.format(gajiLembur));
        System.out.println("----------------------------------------");
        System.out.println("   Total Penghasilan (Gaji Pokok + Lembur): " + rupiahFormat.format(totalPenghasilan));

        input.close();
    }
}
