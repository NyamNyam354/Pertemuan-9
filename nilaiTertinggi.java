import java.util.Scanner;
public class nilaiTertinggi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] nilai;
        int jumlahNilai = 0;

        System.out.print("Masukkan jumlah nilai: ");
        jumlahNilai = sc.nextInt();

        nilai = new int[jumlahNilai];

        for (int i = 0; i < jumlahNilai; i++) {
            System.out.print("Masukkan nilai ke-" + (i + 1) + ": ");
            nilai[i] = sc.nextInt();
        }
        
        int nilaiMax = getNilaiMax(nilai);
        System.out.println("Nilai tertinggi: " + nilaiMax);

        sc.close();
    }

    static int getNilaiMax(int[] nilai) {
        int nilaiMax = 0;
        for (int i = 0 ; i < nilai.length; i++) {
            if (nilai[i] > nilaiMax) {
                nilaiMax = nilai[i];
            }
        }
        return nilaiMax;
    }
}
