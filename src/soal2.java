import java.util.ArrayList;
import java.util.Scanner;

public class soal2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Data kereta
        String[][] kereta = {
                {"Ekonomi", "50000", "2%", "Tidak Ada", "Tidak Ada"},
                {"Bisnis", "100000", "5%", "Ada", "Tidak Ada"},
                {"Eksekutif", "200000", "7%", "Ada", "Tidak Ada"},
                {"Pariwisata", "300000", "10%", "Ada", "Ada"}
        };

        ArrayList<String> pesanan = new ArrayList<>();
        int pilihan;

        do {
            System.out.println("\n===== MENU KERETA API =====");
            System.out.println("1. Melihat Daftar Kereta Api");
            System.out.println("2. Melihat Daftar Kereta Api yang ada AC");
            System.out.println("3. Melihat Daftar Kereta Api yang ada Colokan");
            System.out.println("4. Memesan Tiket Kereta Api");
            System.out.println("5. Melihat Pesanan Tiket");
            System.out.println("0. Keluar");
            System.out.print("Masukkan pilihan: ");
            pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.println("Jenis\tHarga\tDiskon\tAC\tColokan");
                    for (String[] k : kereta) {
                        System.out.println(k[0] + "\t" + k[1] + "\t" + k[2] + "\t" + k[3] + "\t" + k[4]);
                    }
                    break;

                case 2:
                    System.out.println("Kereta dengan AC:");
                    for (String[] k : kereta) {
                        if (k[3].equalsIgnoreCase("Ada")) {
                            System.out.println(k[0] + " - Harga: " + k[1]);
                        }
                    }
                    break;

                case 3:
                    System.out.println("Kereta dengan Colokan:");
                    for (String[] k : kereta) {
                        if (k[4].equalsIgnoreCase("Ada")) {
                            System.out.println(k[0] + " - Harga: " + k[1]);
                        }
                    }
                    break;

                case 4:
                    System.out.println("Pilih kereta yang ingin dipesan:");
                    for (int i = 0; i < kereta.length; i++) {
                        System.out.println((i+1) + ". " + kereta[i][0] + " - Harga: " + kereta[i][1]);
                    }
                    System.out.print("Masukkan nomor kereta: ");
                    int nomor = input.nextInt();
                    if (nomor >= 1 && nomor <= kereta.length) {
                        pesanan.add(kereta[nomor-1][0]);
                        System.out.println("Pesanan " + kereta[nomor-1][0] + " berhasil ditambahkan.");
                    } else {
                        System.out.println("Nomor tidak valid.");
                    }
                    break;

                case 5:
                    System.out.println("Daftar Pesanan Tiket:");
                    if (pesanan.isEmpty()) {
                        System.out.println("Belum ada pesanan.");
                    } else {
                        for (int i = 0; i < pesanan.size(); i++) {
                            System.out.println((i+1) + ". " + pesanan.get(i));
                        }
                    }
                    break;

                case 0:
                    System.out.println("Program selesai.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 0);
    }
}