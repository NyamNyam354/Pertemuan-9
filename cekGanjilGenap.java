import java.util.Scanner;
public class cekGanjilGenap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int angka = 0;
       
        System.out.print("Masukkan angka: ");
        angka = sc.nextInt();

        int hasil = isGanjil(angka);
        System.out.println("Hasil: " + (hasil == 1 ? "Genap" : "Ganjil"));
        sc.close();
    }

    static int isGanjil(int angka) {
        boolean hasil;
        if (angka % 2 == 0) {
            hasil = true;
        } else {
            hasil = false;
        }
        return hasil ? 1 : 0;
    }
}
