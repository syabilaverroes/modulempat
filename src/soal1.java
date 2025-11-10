import java.util.ArrayList;
import java.util.Scanner;
/*
Muhammad Syabil Averroes
255150407111025
*/
public class soal1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Integer> data = new ArrayList<>();
        int pilihan;
        do {
            System.out.println("\n=====MENU=====");
            System.out.println("1. input data");
            System.out.println("2. lihat data");
            System.out.println("3. average");
            System.out.println("4. sum");
            System.out.println("5. max");
            System.out.println("6. min");
            System.out.println("0. keluar");
            System.out.println("masukkan pilihan: ");
            pilihan = input.nextInt();
            switch (pilihan) {
                case 1:
                    System.out.println("masukkan jumlah data :");
                    int n = input.nextInt();
                    for (int i = 0; i < n; i++) {
                        System.out.println("data ke-" + (i + 1) + ":");
                        data.add(input.nextInt());

                    }
                    break;
                case 2:
                    System.out.println("data: " + data);
                    break;
                case 3:
                    if(data.isEmpty()){
                        System.out.println("data kosong");
                    } else {
                        double sum = 0;
                        for (int d : data) sum += d;
                        double average = sum / data.size();
                        System.out.println("rata-rata: " + average);
                    }
                    break;
                case 4:
                    if (data.isEmpty()) {
                        System.out.println("Data kosong!");
                    } else {
                        int sum = 0;
                        for (int d : data) sum += d;
                        System.out.println("Jumlah: " + sum);
                    }
                    break;

                case 5:
                    if (data.isEmpty()) {
                        System.out.println("Data kosong!");
                    } else {
                        int max = data.get(0);
                        for (int d : data) if (d > max) max = d;
                        System.out.println("Maksimum: " + max);
                    }
                    break;

                case 6:
                    if (data.isEmpty()) {
                        System.out.println("Data kosong!");
                    } else {
                        int min = data.get(0);
                        for (int d : data) if (d < min) min = d;
                        System.out.println("Minimum: " + min);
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