import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Operasi operasi = new Operasi();

        System.out.print("Masukkan angka pertama: ");
        int a = input.nextInt();

        System.out.print("Masukkan angka kedua: ");
        int b = input.nextInt();

        int hasilTambah = operasi.tambah(a, b);
        int hasilKali = operasi.kali(a, b);

        System.out.println("Hasil Tambah: " + hasilTambah);
        System.out.println("Hasil Kali: " + hasilKali);

        input.close();
    }
}

class Operasi {
    public int tambah(int x, int y) {
        return x + y;
    }

    public int kali(int x, int y) {
        return x * y;
    }
}