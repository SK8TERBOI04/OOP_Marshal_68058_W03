import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan Nama Anda : ");
        String nama = sc.nextLine();

        int pilihan;
        do {
            System.out.println("\n-----------------------------");
            System.out.println("String anda : " + nama);
            System.out.println("1. charAt");
            System.out.println("2. length");
            System.out.println("3. substring(n)");
            System.out.println("4. substring(m,n)");
            System.out.println("5. contains");
            System.out.println("6. concat");
            System.out.println("7. replace");
            System.out.println("8. split");
            System.out.println("9. lowerCase");
            System.out.println("10. upperCase");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu : ");
            pilihan = sc.nextInt();
            sc.nextLine();

            if (pilihan == 1) {
                System.out.println("-----charAt-----");
                System.out.print("Input indeks : ");
                int idx = sc.nextInt();
                System.out.println("Hasil : " + nama.charAt(idx));
            } else if (pilihan == 2) {
                System.out.println("-----length-----");
                System.out.println("Hasil : " + nama.length());
            } else if (pilihan == 3) {
                System.out.println("-----substring(n)-----");
                System.out.print("Input mulai : ");
                int start = sc.nextInt();
                System.out.println("Hasil : " + nama.substring(start));
            } else if (pilihan == 4) {
                System.out.println("-----substring(m,n)-----");
                System.out.print("Input mulai : ");
                int m = sc.nextInt();
                System.out.print("Input akhir : ");
                int n = sc.nextInt();
                System.out.println("Hasil : " + nama.substring(m, n));
            } else if (pilihan == 5) {
                System.out.println("-----contains-----");
                System.out.print("Input substring : ");
                String sub = sc.nextLine();
                System.out.println("Hasil : " + nama.contains(sub));
            } else if (pilihan == 6) {
                System.out.println("-----concat-----");
                System.out.print("Input tambahan : ");
                String tambahan = sc.nextLine();
                System.out.println("Hasil : " + nama.concat(" " + tambahan));
            } else if (pilihan == 7) {
                System.out.println("-----replace-----");
                System.out.print("Input kata yang diganti : ");
                String lama = sc.nextLine();
                System.out.print("Input kata pengganti : ");
                String baruStr = sc.nextLine();
                System.out.println("Hasil : " + nama.replace(lama, baruStr));
            } else if (pilihan == 8) {
                System.out.println("-----split-----");
                System.out.print("Input pemisah : ");
                String pemisah = sc.nextLine();
                String[] hasilSplit = nama.split(pemisah);
                for (String h : hasilSplit) {
                    System.out.println(h);
                }
            } else if (pilihan == 9) {
                System.out.println("-----lowerCase-----");
                System.out.println("Hasil : " + nama.toLowerCase());
            } else if (pilihan == 10) {
                System.out.println("-----upperCase-----");
                System.out.println("Hasil : " + nama.toUpperCase());
            } else if (pilihan == 0) {
                System.out.println("Program selesai.");
            } else {
                System.out.println("Pilihan tidak valid.");
            }

        } while (pilihan != 0);

        sc.close();
    }
}
