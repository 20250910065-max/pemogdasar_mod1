import java.util.Scanner;
public class PostTest_Mod4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan nilai akhir (0-100) : ");
        double nilaiAkhir = input.nextDouble();
        String mutu;

        if (nilaiAkhir < 0 || nilaiAkhir > 100) {
            mutu = "tidak valid";
        } else if (nilaiAkhir <= 50) {
            mutu = "D";
        } else if (nilaiAkhir <= 70) {
            mutu = "C";
        } else if (nilaiAkhir <= 90) {
            mutu = "B";
        } else {
            mutu = "A";
        }

        System.out.println("Nilai akhir : " + nilaiAkhir);
        System.out.println("Mutu        : " + mutu);
    }
}