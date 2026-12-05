import java.util.Scanner;
public class Pegawai_22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int jumlahPegawai, terbanyak;
        String status;

        System.out.print("Masukkan jumlah pegawai: ");
        jumlahPegawai = sc.nextInt();

        String[] namaPegawai = new String[jumlahPegawai];
        int[][] jamKerja = new int[jumlahPegawai][5];
        int[] totalHari = new int[5];

        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.print("Nama Pegawai ke-" + (i + 1) + ": ");
            namaPegawai[i] = sc.next();

            for (int j = 0; j < 5; j++) {
                System.out.print("Jam kerja hari ke-" + (j + 1) + ": ");
                jamKerja[i][j] = sc.nextInt();
                if (jamKerja[i][j] < 0 || jamKerja[i][j] > 12) {
                    System.out.println("Jam tidak valid, ulangi!");
                    j--;
                } else {
                    totalHari[j] += jamKerja[i][j];
                }
            }
        }
      
        System.out.println("==== Rekap Jam Kerja Pegawai ====");

        for (int i =0; i < jumlahPegawai; i++) {
            int total = 0;
            for (int j = 0; j < 5; j++) {
                total += jamKerja[i][j];
            }
            terbanyak = cariJamTerbanyak(jamKerja[i]);
            status = tentukanStatusLembur(total);

            System.out.println("Pegawai         : " + namaPegawai[i]);
            System.out.println("Total Jam Kerja : " + total);
            System.out.println("Jam Terbanyak   : " + terbanyak);
            System.out.println("Status Lembur   : " + status);
            System.out.println();
        }

        System.out.println("==== TOTAL JAM KERJA PER HARI ====");
        int hariTertingi = 0;
        for (int i = 0; i < 5; i++) {
            System.out.println("Hari ke-" + (i + 1) + ": " + totalHari[i]);
            if (totalHari[i] > totalHari[hariTertingi]) {
                hariTertingi = i;
            }
        }

        System.out.println("Hari tertinggi adalah Hari ke-" + (hariTertingi + 1));
    }

    public static int cariJamTerbanyak(int[] jam) {
        int terbesar = jam[0];
        for (int i = 1; i < jam.length; i++) {
            if (jam[i] > terbesar) {
                terbesar = jam[i];
            }
        }
        return terbesar;
    }

    public static String tentukanStatusLembur(int total) {
        if (total > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }
}
