import java.util.Scanner;

public class MataKuliah22Demo {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.print("Masukkan jumlah Mata Kuliah: ");
        int jumlah = Integer.parseInt(scn.nextLine());
        MataKuliah22[] arrayOfMataKuliah22 = new MataKuliah22[jumlah];
        for (int i = 0; i < jumlah; i++) {
            arrayOfMataKuliah22[i] = new MataKuliah22(); // wajib buat objek dulu
            System.out.println("Masukkan Data Mata Kuliah ke-" + (i + 1));
            System.out.print("Kode        : ");
            String kode = scn.nextLine();
            System.out.print("Nama        : ");
            String nama = scn.nextLine();
            System.out.print("SKS         : ");
            int sks = Integer.parseInt(scn.nextLine());
            System.out.print("Jumlah Jam  : ");
            int jumlahJam = Integer.parseInt(scn.nextLine());
            arrayOfMataKuliah22[i].tambahData(kode, nama, sks, jumlahJam);
            System.out.println("========================================");
        }
        System.out.println("===== DATA MATA KULIAH =====");
        for (int i = 0; i < jumlah; i++) {
            arrayOfMataKuliah22[i].cetakInfo();
        }
    }
}