class NilaiMahasiswa extends Mahasiswa {
    int nilai;
    char grade;
    String keterangan;

    NilaiMahasiswa(String nim, String nama, int nilai) {
        super(nim, nama);
        this.nilai = nilai;
    }

    void prosesNilai() {
        if (nilai < 0 || nilai > 100) {
            keterangan = "Input nilai anda salah";
        } else if (nilai >= 80) {
            grade = 'A';
            keterangan = "Lulus";
        } else if (nilai >= 70) {
            grade = 'B';
            keterangan = "Lulus";
        } else if (nilai >= 60) {
            grade = 'C';
            keterangan = "Lulus";
        } else if (nilai >= 50) {
            grade = 'D';
            keterangan = "Tidak Lulus";
        } else {
            grade = 'E';
            keterangan = "Tidak Lulus";
        }
    }

    void tampil() {
        System.out.println("\n=======================================");
        System.out.println("        DATA NILAI MAHASISWA");
        System.out.println("=======================================");
        System.out.println("NIM        : " + nim);
        System.out.println("Nama       : " + nama);
        System.out.println("Nilai      : " + nilai);

        if (nilai >= 0 && nilai <= 100) {
            System.out.println("Grade      : " + grade);
        }

        System.out.println("Keterangan : " + keterangan);
        System.out.println("Rata-rata  : " + nilai);
        System.out.println("=======================================");
    }
}