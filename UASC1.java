import java.util.Scanner;

public class UASC1 {
    
    //deklarasi Variable dan Scanner
    Scanner sc = new Scanner(System.in);
    String[] namaPeminjam = new String[2];
    String[] judulBuku = new String[2];
    int[] hariPeminjaman = new int[2];
    String[] jenisAnggota = new String[2];
    double[] totalBiaya = new double[2];
    String[] kategoriPeminjaman = new String[2];
    boolean dataDisimpan = false;
    int jumlahPeminjaman = 0;

    
    public void tampilkanMenuUtama() {          //method untuk menu
        System.out.println("\n===== SISTEM PEMINJAMAN BUKU =====");
        System.out.println("1. Mencatat Peminjaman Buku");
        System.out.println("2. Menampilkan Seluruh Data Peminjaman");
        System.out.println("3. Menampilkan Ringkasan Peminjaman");
        System.out.println("4. Keluar dari Program");
        System.out.print("Pilih menu (1-4): ");
    }

   
    public int inputPilihan() {         //method untuk gawe input pilihan menu
        try {
            int pilihan = sc.nextInt();
            sc.nextLine();
            return pilihan;
        } catch (Exception e) {
            sc.nextLine();
            return -1;
        }
    }

    
    public double hitungBiaya(int hari, String jenis) {         //method untuk menghitung biaya sesuai jenis anggota
        double biayaPerHari = 0;

        if (jenis.equalsIgnoreCase("Siswa")) {
            biayaPerHari = 1000;
        } else if (jenis.equalsIgnoreCase("Mahasiswa")) {
            biayaPerHari = 1500;
        } else if (jenis.equalsIgnoreCase("Umum")) {
            biayaPerHari = 2000;
        }

        double totalBiaya = biayaPerHari * hari;

        
        if (hari > 7) {
            totalBiaya = totalBiaya - (totalBiaya * 0.1);       //diskon 10% jika lebih dari 7 hari
        }

        return totalBiaya;
    }

    
    public String tentukanKategori(double biaya) {      //method untuk menentukan kategori
        String kategori;

        if (biaya < 10000) {
            kategori = "Hemat";
        } else if (biaya >= 10000 && biaya <= 20000) {
            kategori = "Standar";
        } else {
            kategori = "Premium";
        }

        return kategori;
    }

    
    public void catatPeminjamanBuku() {     //membuat method untuk mencatat peminjaman
        System.out.println("\n===== MENCATAT PEMINJAMAN BUKU =====");
        for (int i = 0; i < 2; i++) {
            
            System.out.println("\n=== Peminjaman ke-" + (i + 1) + " ===");

            System.out.print("Nama peminjam: ");
            namaPeminjam[i] = sc.nextLine();

            System.out.print("Judul buku: ");
            judulBuku[i] = sc.nextLine();

            System.out.print("Jumlah hari peminjaman: ");
            try {
                hariPeminjaman[i] = sc.nextInt();
                sc.nextLine();

                if (hariPeminjaman[i] <= 0) {
                    System.out.println("Jumlah hari harus lebih dari 0.");
                    i--;
                    continue;
                }
            } catch (Exception e) {
                System.out.println("Input tidak valid. Masukkan angka.");
                sc.nextLine();
                i--;
                continue;
            }

            System.out.println("Pilih jenis anggota:");
            System.out.println("1. Siswa     (Rp1.000 per hari)");
            System.out.println("2. Mahasiswa (Rp1.500 per hari)");
            System.out.println("3. Umum      (Rp2.000 per hari)");
            System.out.print("Pilih (1-3): ");

            try {
                int pilihanJenis = sc.nextInt();
                sc.nextLine();

                if (pilihanJenis == 1) {
                    jenisAnggota[i] = "Siswa";
                } else if (pilihanJenis == 2) {
                    jenisAnggota[i] = "Mahasiswa";
                } else if (pilihanJenis == 3) {
                    jenisAnggota[i] = "Umum";
                } else {
                    System.out.println("Pilihan tidak valid.");
                    i--;
                    continue;
                }
            } catch (Exception e) {
                System.out.println("Input tidak valid. Masukkan angka.");
                sc.nextLine();
                i--;
                continue;
            }

            //menghitung total biaya
            totalBiaya[i] = hitungBiaya(hariPeminjaman[i], jenisAnggota[i]);

            //menentukan kategori peminjaman
            kategoriPeminjaman[i] = tentukanKategori(totalBiaya[i]);

            System.out.println("\nPeminjaman berhasil dicatat");
            System.out.println("Total biaya : Rp." +  totalBiaya[i]);
            if (hariPeminjaman[i] > 7) {
                System.out.println("(Mendapat diskon 10%)");
            }
            System.out.println("Kategori    : " + kategoriPeminjaman[i]);

            jumlahPeminjaman++;
        }

        dataDisimpan = true;
    }

    //method untuk menampilkan seluruh data peminjaman
    public void tampilkanSeluruDataPeminjaman() {
        System.out.println("\n=== DAFTAR PEMINJAMAN BUKU ===");

        if (!dataDisimpan || jumlahPeminjaman == 0) {
            System.out.println("Data peminjaman belum tersedia.");
            return;
        }

        for (int i = 0; i < jumlahPeminjaman; i++) {

            System.out.println("Nama Peminjam   : " + namaPeminjam[i]);
            System.out.println("Judul Buku      : " + judulBuku[i]);
            System.out.println("Jenis Anggota   : " + jenisAnggota[i]);
            System.out.println("Hari Peminjaman : " + hariPeminjaman[i] + " Hari");
            System.out.println("Biaya Pinjam    : " + "Rp." +totalBiaya[i]);
            System.out.println("Kategori        : " + kategoriPeminjaman[i] + "\n");
        }

    }

    //method untuk menampilkan ringkasan peminjaman
    public void tampilkanRingkasanPeminjaman() {
        System.out.println("\n=== RINGKASAN PEMINJAMAN ===");

        if (!dataDisimpan || jumlahPeminjaman == 0) {
            System.out.println("Ringkasan tidak dapat ditampilkan. Data peminjaman belum tersedia.");
            return;
        }

        //menghitung total pendapatan
        double totalPendapatan = 0;
        for (int i = 0; i < jumlahPeminjaman; i++) {
            totalPendapatan = totalPendapatan + totalBiaya[i];
        }

        //jumlah peminjaman berdasarkan jenis anggota
        int jumlahSiswa = 0;
        int jumlahMahasiswa = 0;
        int jumlahUmum = 0;

        for (int i = 0; i < jumlahPeminjaman; i++) {
            if (jenisAnggota[i].equalsIgnoreCase("Siswa")) {
                jumlahSiswa++;
            } else if (jenisAnggota[i].equalsIgnoreCase("Mahasiswa")) {
                jumlahMahasiswa++;
            } else if (jenisAnggota[i].equalsIgnoreCase("Umum")) {
                jumlahUmum++;
            }
        }

        System.out.println("Total Pendapatan: Rp" +  totalPendapatan);
        System.out.println("\nJumlah Peminjaman Berdasarkan Jenis Anggota:");
        System.out.println("  Siswa: " + jumlahSiswa);
        System.out.println("  Mahasiswa: " + jumlahMahasiswa);
        System.out.println("  Umum: " + jumlahUmum);
        System.out.println("Total Peminjaman: " + jumlahPeminjaman);
    }

   
    public void keluarProgram() {   //method untuk di gawe keluar dari program
        System.out.println("\n=== TERIMA KASIH TELAH MENGGUNAKAN SISTEM PEMINJAMAN BUKU ===");
    }

    public static void main(String[] args) {
        UASC1 sistem = new UASC1();

        boolean lanjut = true;

        
        while (lanjut) {                            //membuat perulangan untuk menampilkan menu dan switch case
            sistem.tampilkanMenuUtama();
            int pilihan = sistem.inputPilihan();

           
            switch (pilihan) {
                case 1:
                    sistem.catatPeminjamanBuku();
                    break;
                case 2:
                    sistem.tampilkanSeluruDataPeminjaman();
                    break;
                case 3:
                    sistem.tampilkanRingkasanPeminjaman();
                    break;
                case 4:
                    sistem.keluarProgram();
                    lanjut = false;
                    break;
                default:
                    System.out.println("Pilihan menu tidak valid. Silakan pilih 1-4.");
            }
        }

        sistem.sc.close();
    }
}
