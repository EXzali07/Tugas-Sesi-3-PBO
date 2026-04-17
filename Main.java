import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan NIM   : ");
        String nim = input.nextLine();

        System.out.print("Masukkan Nama  : ");
        String nama = input.nextLine();

        System.out.print("Masukkan Nilai : ");
        int nilai = input.nextInt();

        NilaiMahasiswa mhs = new NilaiMahasiswa(nim, nama, nilai);

        mhs.prosesNilai();
        mhs.tampil();
    }
}