import java.util.Scanner;

public class Mahasiswa22Demo {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        Mahasiswa22[] arrayOfMahasiswa = new Mahasiswa22[3];
        Mahasiswa22[] myArrayOfMahasiswa = new Mahasiswa22[3];

        String dummy;

        for(int i=0; i<3;i++){
            arrayOfMahasiswa[i] = new Mahasiswa22();

            System.out.println("Masukkan Data Mahasiswa ke-"+(i+1));
            System.out.print("NIM       : " );
            arrayOfMahasiswa[i].nim = scn.nextLine();
            System.out.print("nama      : " );
            arrayOfMahasiswa[i].nama = scn.nextLine();
            System.out.print("kelas     : " );
            arrayOfMahasiswa[i].kelas = scn.nextLine();
            System.out.print("IPK       : " );
            dummy = scn.nextLine();
            arrayOfMahasiswa[i].ipk = Float.parseFloat(dummy);
            System.out.println("================================");

        }

        for(int i=0;i<3;i++){
            // System.out.println("Data Mahasiswa ke-"+(i+1));
            // System.out.println("NIM     : " + arrayOfMahasiswa[i].nim);
            // System.out.println("nama    : " + arrayOfMahasiswa[i].nama);
            // System.out.println("kelas   : " + arrayOfMahasiswa[i].kelas);
            // System.out.println("IPK     : " + arrayOfMahasiswa[i].ipk);
            // System.out.println("================================");
            arrayOfMahasiswa[i].cetakInfo();
        }
        // arrayOfMahasiswa[0] = new Mahasiswa22();
        // arrayOfMahasiswa[0].nim = "254107060118";
        // arrayOfMahasiswa[0].nama = "Rakai Wikrama Wardhana";
        // arrayOfMahasiswa[0].kelas = "SIB 1A";
        // arrayOfMahasiswa[0].ipk = (float) 4.0;
        // arrayOfMahasiswa[1] = new Mahasiswa22();
        // arrayOfMahasiswa[1].nim = "254117161119";
        // arrayOfMahasiswa[1].nama = "Avita Ainu Nur Ilmi";
        // arrayOfMahasiswa[1].kelas = "AKM 1A";
        // arrayOfMahasiswa[1].ipk = (float) 4.0;
        // arrayOfMahasiswa[2] = new Mahasiswa22();
        // arrayOfMahasiswa[2].nim = "254127262120";
        // arrayOfMahasiswa[2].nama = "Edgina Jasmine Azzahra";
        // arrayOfMahasiswa[2].kelas = "TKJBBA 1A";
        // arrayOfMahasiswa[2].ipk = (float) 4.0;
        // System.out.println("NIM     : " + arrayOfMahasiswa[1].nim);
        // System.out.println("Nama     : " + arrayOfMahasiswa[1].nama);
        // System.out.println("Kelas    : " + arrayOfMahasiswa[1].kelas);
        // System.out.println("IPK    : " + arrayOfMahasiswa[1].ipk);
        // System.out.println("================================");
        // System.out.println("NIM     : " + arrayOfMahasiswa[2].nim);
        // System.out.println("Nama     : " + arrayOfMahasiswa[2].nama);
        // System.out.println("Kelas    : " + arrayOfMahasiswa[2].kelas);
        // System.out.println("IPK    : " + arrayOfMahasiswa[2].ipk);
        // System.out.println("================================");

    }
}
