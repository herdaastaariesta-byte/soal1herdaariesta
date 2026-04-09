import java.util.Scanner;

public class MainHitung {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Hitung h = new Hitung();

        int a, b;

        System.out.print("Masukkan angka pertama: ");
        a = input.nextInt();

        System.out.print("Masukkan angka kedua: ");
        b = input.nextInt();

        System.out.println("Penjumlahan: " + Hitung.tambah(a, b));
        System.out.println("Pengurangan: " + Hitung.kurang(a, b));
        System.out.println("Perkalian: " + h.kali(a, b));
        System.out.println("Pembagian: " + h.bagi(a, b));

        // TANPA INPUT → langsung pakai angka
        String hasil = h.sederhana(8, 12);
        System.out.println("Hasil pecahan sederhana: " + hasil);

        input.close();
    }
}