public class DataDosen22 {

    // a. tampilkan semua data
    public void dataSemuaDosen(Dosen22[] arrayOfDosen) {
        int no = 1;
        for (Dosen22 d : arrayOfDosen) {
            System.out.println("Data Dosen ke-" + no++);
            d.cetakInfo();
        }
    }

    // b. jumlah dosen per jenis kelamin
    public void jumlahDosenPerJenisKelamin(Dosen22[] arrayOfDosen) {
        int pria = 0, wanita = 0;
        for (Dosen22 d : arrayOfDosen) {
            if (d.jenisKelamin) pria++;
            else wanita++;
        }
        System.out.println("Jumlah Dosen Pria   : " + pria);
        System.out.println("Jumlah Dosen Wanita : " + wanita);
    }

    // c. rata-rata usia per jenis kelamin
    public void rerataUsiaDosenPerJenisKelamin(Dosen22[] arrayOfDosen) {
        int totalPria = 0, totalWanita = 0;
        int jumlahPria = 0, jumlahWanita = 0;

        for (Dosen22 d : arrayOfDosen) {
            if (d.jenisKelamin) {
                totalPria += d.usia;
                jumlahPria++;
            } else {
                totalWanita += d.usia;
                jumlahWanita++;
            }
        }
        if (jumlahPria > 0)
            System.out.println("Rata-rata usia dosen pria   : " + (totalPria / jumlahPria));

        if (jumlahWanita > 0)
            System.out.println("Rata-rata usia dosen wanita : " + (totalWanita / jumlahWanita));
    }

    // d. dosen paling tua
    public void infoDosenPalingTua(Dosen22[] arrayOfDosen) {
        Dosen22 tertua = arrayOfDosen[0];

        for (Dosen22 d : arrayOfDosen) {
            if (d.usia > tertua.usia) {
                tertua = d;
            }
        }
        System.out.println("Dosen Paling Tua:");
        tertua.cetakInfo();
    }

    // e. dosen paling muda
    public void infoDosenPalingMuda(Dosen22[] arrayOfDosen) {
        Dosen22 termuda = arrayOfDosen[0];

        for (Dosen22 d : arrayOfDosen) {
            if (d.usia < termuda.usia) {
                termuda = d;
            }
        }
        System.out.println("Dosen Paling Muda:");
        termuda.cetakInfo();
    }
}