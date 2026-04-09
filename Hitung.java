public class Hitung {

    // STATIC METHOD
    public static int tambah(int a, int b) {
        return a + b;
    }

    public static int kurang(int a, int b) {
        return a - b;
    }

    // NON-STATIC METHOD
    public int kali(int a, int b) {
        return a * b;
    }

    public double bagi(int a, int b) {
        if (b == 0) {
            System.out.println("Tidak bisa dibagi 0!");
            return 0;
        }
        return (double) a / b;
    }

    // METHOD SEDERHANA (return String)
    public String sederhana(int pembilang, int penyebut) {
        int fpb = cariFPB(pembilang, penyebut);

        pembilang /= fpb;
        penyebut /= fpb;

        return pembilang + "/" + penyebut;
    }

    private int cariFPB(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}