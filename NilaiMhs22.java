import java.util.Scanner;
public class NilaiMhs22 {
    public static void main(String[] args) {
        Scanner sc = new  Scanner(System.in);

        int jumlahMhs = 0, jumlahLulus = 0, jumlahTidakLulus = 0;
        String tambah;

        do {
            System.out.println("\n=== INPUT DATA MAHASISWA ===");
            System.out.print("Masukkan nama mahasiswa: ");
            String nama = sc.nextLine();

            double kuis, uts, uas;
            double[] tugas = new double[5];

            do {
                System.out.print("Masukkan nilai Kuis: ");
                kuis = sc.nextDouble();

                if (kuis < 0 || kuis > 100) {
                    System.out.println("Nilai tidak valid, ulangi!");
                }
            } while (kuis < 0 || kuis > 100);

            do {
                System.out.print("Masukkan nilai UTS: ");
                uts = sc.nextDouble();

                if (uts < 0 || uts > 100) {
                    System.out.println("Nilai tidak valid, ulangi!");
                }
            } while (uts < 0 || uts > 100);

            do {
                System.out.print("Masukkan nilai UAS: ");
                uas = sc.nextDouble();

                if (uas < 0 || uas > 100) {
                    System.out.println("Nilai tidak valid, ulangi!");
                }
            } while (uas < 0 || uas > 100);

            double totalTugas = 0;

            for (int i = 0; i < tugas.length; i++) {

                do {
                    System.out.print("Masukkan nilai Tugas ke-" + (i + 1) + ": ");
                    tugas[i] = sc.nextDouble();

                    if (tugas[i] < 0 || tugas[i] > 100) {
                        System.out.println("Nilai tidak valid, ulangi!");
                    }

                } while (tugas[i] < 0 || tugas[i] > 100);

                totalTugas += tugas[i];
            }

            double rataTugas = totalTugas / 5.0;

            double na = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(na);

            jumlahMhs++;

            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            System.out.println("\n=== HASIL NILAI MAHASISWA ===");
            System.out.println("Nama: " + nama);
            System.out.println("Rata-rata tugas: " + rataTugas);
            System.out.println("Nilai akhir: " + na);
            System.out.println("Status: " + status);

            sc.nextLine();

            System.out.print("\nTambah mahasiswa? (y/t): ");
            tambah = sc.nextLine();

        } while (tambah.equalsIgnoreCase("y"));

        System.out.println("\n=== REKAP AKHIR ===");
        System.out.println("Jumlah mahasiswa: " + jumlahMhs);
        System.out.println("Jumlah lulus: " + jumlahLulus);
        System.out.println("Jumlah tidak lulus: " + jumlahTidakLulus);

        sc.close();

    }

    public static double hitungNilaiAkhir(
        double kuis, double uts, double uas, double rataTugas) {

        double na = (0.35 * kuis) +
                    (0.15 * uts) +
                    (0.30 * uas) +
                    (0.20 * rataTugas);

        return na;
    }

    public static String tentukanStatus(double na) {
        if (na > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }
}