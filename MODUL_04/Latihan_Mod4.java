import javax.swing.JOptionPane;

public class Latihan_Mod4 {
    public static void main(String[] args) {
        double tugas = Double.parseDouble(
            JOptionPane.showInputDialog("Masukkan Nilai TUGAS (0-100):"));
        double uts = Double.parseDouble(
            JOptionPane.showInputDialog("Masukkan Nilai UTS (0-100):"));
        double uas = Double.parseDouble(
            JOptionPane.showInputDialog("Masukkan Nilai UAS (0-100):"));

        // Bobot (ubah sesuai rumus di buku)
        double nilaiAkhir = (tugas * 0.30) + (uts * 0.30) + (uas * 0.40);

        String mutu;
        if (nilaiAkhir < 0 || nilaiAkhir > 100) {
            mutu = "Nilai tidak valid!";
        } else if (nilaiAkhir <= 50) {
            mutu = "D";
        } else if (nilaiAkhir <= 70) {
            mutu = "C";
        } else if (nilaiAkhir <= 90) {
            mutu = "B";
        } else {
            mutu = "A";
        }

        JOptionPane.showMessageDialog(null,
            "Nilai Tugas : " + tugas +
            "\nNilai UTS   : " + uts +
            "\nNilai UAS   : " + uas +
            "\nNilai Akhir : " + nilaiAkhir +
            "\nMutu        : " + mutu);
    }
}