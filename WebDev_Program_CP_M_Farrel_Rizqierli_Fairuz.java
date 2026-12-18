
// library untuk membaca input dari keyboard
import java.util.Scanner;

public class WebDev_Program_CP_M_Farrel_Rizqierli_Fairuz {

    public static void main(String[] args) {
        // buat objek Scanner untuk baca input
        Scanner sc = new Scanner(System.in);

        // jumlah kasus uji
        int t;
        // baca t dari input dan pastikan 1 <= t <= 100
        do {
            t = sc.nextInt();
        } while (t < 1 || t > 100);

        // ulangi proses sebanyak t kali, t > 0
        while (t-- > 0) {
            // nyimpan string yang mau dicari
            String s;
            // baca string
            s = sc.next();

            // cek constraint, panjang string 1-100
            if (s.length() < 1 || s.length() > 100) {
                System.out.println("TIDAK VALID");
                continue;
            }

            // hitung berapa kali huruf G dan C muncul dari awal sampai akhir string
            int jumlahG = 0;
            int jumlahC = 0;
            // penanda apakah semua huruf hanya G, D, atau C
            boolean karakterValid = true;
            for (int i = 0; i < s.length(); i++) {
                char ch = s.charAt(i);
                // cek constraint, karakter hanya boleh G, D, atau C
                if (ch != 'G' && ch != 'D' && ch != 'C') {
                    karakterValid = false;
                    break;
                }
                if (ch == 'G')
                    jumlahG++;
                if (ch == 'C')
                    jumlahC++;
            }

            // cari apakah ada teks DGD
            boolean adaDGD = s.contains("DGD");

            // cek constraint karakter dan dua syarat valid, jumlah sama dan gada dgd
            if (karakterValid && jumlahG == jumlahC && !adaDGD) {
                System.out.println("VALID");
            } else {
                System.out.println("TIDAK VALID");
            }
        }
    }
}
