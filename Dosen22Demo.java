import java.util.Scanner;

public class Dosen22Demo {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.print("Masukkan jumlah dosen: ");
        int jumlah = Integer.parseInt(scn.nextLine());
        Dosen22[] arrayOfDosen = new Dosen22[jumlah];
        for (int i = 0; i < jumlah; i++) {
            System.out.println("Masukkan Data Dosen ke-" + (i+1));
            System.out.print("Kode : ");
            String kode = scn.nextLine();
            System.out.print("Nama : ");
            String nama = scn.nextLine();
            System.out.print("Jenis Kelamin (P/W) : ");
            boolean jk = scn.nextLine().equalsIgnoreCase("P");
            System.out.print("Usia : ");
            int usia = Integer.parseInt(scn.nextLine());
            arrayOfDosen[i] = new Dosen22(kode, nama, jk, usia);
            System.out.println("--------------------------------");
        }

        DataDosen22 data = new DataDosen22();
        data.dataSemuaDosen(arrayOfDosen);
        data.jumlahDosenPerJenisKelamin(arrayOfDosen);
        data.rerataUsiaDosenPerJenisKelamin(arrayOfDosen);
        data.infoDosenPalingTua(arrayOfDosen);
        data.infoDosenPalingMuda(arrayOfDosen);
    }
}