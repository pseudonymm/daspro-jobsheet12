import java.util.Scanner;

public class NilaiMhs04 {
    public static double hitungNilaiAkhir(int kuis, int uts, int uas, double rataTugas) {
        return 0.35 * kuis + 0.15 * uts + 0.30 * uas + 0.20 * rataTugas;
    }

    public static String tentukanStatus(double na) {
        if (na > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    public static int inputNilai(Scanner sc, String label) {
        int nilai;
        while (true) {
            System.out.print(label + ": ");
            nilai = sc.nextInt();
            if (nilai >= 0 && nilai <= 100) {
                return nilai;
            }
            System.out.println("Nilai tidak valid, ulangi!");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int jumlah = 0;
        int lulus = 0;
        int tidakLulus = 0;
        String lagi;

        do {
            System.out.print("Nama mahasiswa: ");
            String nama = sc.nextLine();

            int kuis = inputNilai(sc, "Nilai Kuis");
            int uts = inputNilai(sc, "Nilai UTS");
            int uas = inputNilai(sc, "Nilai UAS");

            int totalTugas = 0;
            for (int i = 0; i < 5; i++) {
                totalTugas += inputNilai(sc, "Nilai Tugas " + (i + 1));
            }
            double rataTugas = totalTugas / 5.0;

            double na = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(na);

            jumlah++;
            if (status.equals("LULUS")) {
                lulus++;
            } else {
                tidakLulus++;
            }

            System.out.println(nama + ": NA " + na + " (" + status + ")");

            System.out.print("Tambah mahasiswa? (y/t): ");
            lagi = sc.next();
            sc.nextLine();
        } while (lagi.equalsIgnoreCase("y"));

        System.out.println("Jumlah mahasiswa: " + jumlah);
        System.out.println("Jumlah lulus: " + lulus);
        System.out.println("Jumlah tidak lulus: " + tidakLulus);
    }
}
