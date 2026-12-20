import java.util.Scanner;

public class Pegawai_04 {
    public static int cariJamTerbanyak(int[] jam) {
        int terbanyak = jam[0];
        for (int i = 1; i < jam.length; i++) {
            if (jam[i] > terbanyak) {
                terbanyak = jam[i];
            }
        }
        return terbanyak;
    }

    public static String tentukanStatusLembur(int total) {
        if (total > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Jumlah pegawai: ");
        int jumlah = sc.nextInt();
        sc.nextLine();

        String[] nama = new String[jumlah];
        int[][] jamKerja = new int[jumlah][5];

        for (int i = 0; i < jumlah; i++) {
            System.out.print("Nama pegawai ke-" + (i + 1) + ": ");
            nama[i] = sc.nextLine();

            for (int j = 0; j < 5; j++) {
                while (true) {
                    System.out.print("Jam kerja " + nama[i] + " hari ke-" + (j + 1) + ": ");
                    jamKerja[i][j] = sc.nextInt();
                    if (jamKerja[i][j] >= 0 && jamKerja[i][j] <= 12) {
                        break;
                    }
                    System.out.println("Jam tidak valid, ulangi!");
                }
            }
            sc.nextLine();
        }

        int[] totalHari = new int[5];

        for (int i = 0; i < jumlah; i++) {
            int total = 0;
            for (int j = 0; j < 5; j++) {
                total += jamKerja[i][j];
                totalHari[j] += jamKerja[i][j];
            }

            System.out.println(nama[i] + ": total " + total
                    + ", terbanyak " + cariJamTerbanyak(jamKerja[i])
                    + ", " + tentukanStatusLembur(total));
        }

        System.out.print("Total per hari: ");
        for (int j = 0; j < 5; j++) {
            System.out.print(totalHari[j] + (j < 4 ? ", " : "\n"));
        }

        int hariTertinggi = 0;
        for (int j = 1; j < 5; j++) {
            if (totalHari[j] > totalHari[hariTertinggi]) {
                hariTertinggi = j;
            }
        }
        System.out.println("Hari dengan total jam kerja tertinggi: hari ke-" + (hariTertinggi + 1));
    }
}
