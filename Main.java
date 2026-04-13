import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // =======================
        // DATA MAHASISWA
        // =======================
        Mahasiswa26[] mahasiswa = new Mahasiswa26[3];
        mahasiswa[0] = new Mahasiswa26("22001", "Andi", "Teknik Informatika");
        mahasiswa[1] = new Mahasiswa26("22002", "Budi", "Teknik Informatika");
        mahasiswa[2] = new Mahasiswa26("22003", "Citra", "Sistem Informasi Bisnis");

        // =======================
        // DATA BUKU
        // =======================
        Buku26[] buku = new Buku26[4];
        buku[0] = new Buku26("B001", "Algoritma", 2020);
        buku[1] = new Buku26("B002", "Basis Data", 2019);
        buku[2] = new Buku26("B003", "Pemrograman", 2021);
        buku[3] = new Buku26("B004", "Fisika", 2024);

        // =======================
        // DATA PEMINJAMAN
        // =======================
        Peminjaman26[] pinjam = new Peminjaman26[5];
        pinjam[0] = new Peminjaman26(mahasiswa[0], buku[0], 7);   // Andi Algoritma 7
        pinjam[1] = new Peminjaman26(mahasiswa[1], buku[1], 3);   // Budi Basis Data 3
        pinjam[2] = new Peminjaman26(mahasiswa[2], buku[2], 10);  // Citra Pemrograman 10
        pinjam[3] = new Peminjaman26(mahasiswa[2], buku[3], 6);   // Citra Fisika 6
        pinjam[4] = new Peminjaman26(mahasiswa[0], buku[1], 4);   // Andi Basis Data 4

        int pilih;
        do {
            System.out.println("\n=== SISTEM PEMINJAMAN RUANG BACA JTI ===");
            System.out.println("1. Tampilkan Mahasiswa");
            System.out.println("2. Tampilkan Buku");
            System.out.println("3. Tampilkan Peminjaman");
            System.out.println("4. Urutkan Berdasarkan Denda");
            System.out.println("5. Cari Berdasarkan NIM");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            pilih = sc.nextInt();

            switch (pilih) {
                case 1:
                    System.out.println("\nDaftar Mahasiswa:");
                    for (Mahasiswa26 m : mahasiswa) {
                        m.tampilMahasiswa();
                    }
                    break;

                case 2:
                    System.out.println("\nDaftar Buku:");
                    for (Buku26 b : buku) {
                        b.tampilBuku();
                    }
                    break;

                case 3:
                    System.out.println("\nData Peminjaman:");
                    for (Peminjaman26 p : pinjam) {
                        p.tampilPeminjaman();
                    }
                    break;

                case 4:
                    // SORTING (Selection Sort berdasarkan denda terbesar)
                    for (int i = 0; i < pinjam.length - 1; i++) {
                        int idxMax = i;
                        for (int j = i + 1; j < pinjam.length; j++) {
                            if (pinjam[j].denda > pinjam[idxMax].denda) {
                                idxMax = j;
                            }
                        }
                        Peminjaman26 temp = pinjam[idxMax];
                        pinjam[idxMax] = pinjam[i];
                        pinjam[i] = temp;
                    }

                    System.out.println("\nSetelah diurutkan (Denda terbesar):");
                    for (Peminjaman26 p : pinjam) {
                        p.tampilPeminjaman();
                    }
                    break;

                case 5:
                    System.out.print("\nMasukkan NIM: ");
                    String cariNim = sc.next();

                    boolean ditemukan = false;
                    for (Peminjaman26 p : pinjam) {
                        if (p.mhs.nim.equals(cariNim)) {
                            p.tampilPeminjaman();
                            ditemukan = true;
                        }
                    }

                    if (!ditemukan) {
                        System.out.println("Data peminjaman dengan NIM " + cariNim + " tidak ditemukan!");
                    }
                    break;

                case 0:
                    System.out.println("Terima kasih. Program selesai.");
                    break;

                default:
                    System.out.println("Menu tidak valid!");
            }

        } while (pilih != 0);

        sc.close();
    }
}