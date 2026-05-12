import java.util.Scanner;
public class luasPersegiPanjang {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int panjang = 0, lebar = 0;

        System.out.print("Masukkan panjang persegi panjang: ");
        panjang = sc.nextInt();
        System.out.print("Masukkan lebar persegi panjang: ");
        lebar = sc.nextInt();

        int hasil = hitungluas(panjang, lebar);
        System.out.println("Luas Persegi Panjang: " + hasil);
        sc.close();
    }

    static int hitungluas(int panjang, int lebar) {
        int hasil = panjang * lebar;
        return hasil;
    }

}