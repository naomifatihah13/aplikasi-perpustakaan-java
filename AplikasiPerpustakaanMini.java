import java.util.Scanner;
public class AplikasiPerpustakaanMini {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int pilihan1;
        int pilihan2;
        int pilihan3;

        String[][] bukuOriginal = {
            // Judul, Penulis, Tahun, Genre, Status
            {"Memory", "Omi Fatihah", "2022", "Slice of Life", "Tersedia"},
            {"Badai Halilintar", "Omi Fatihah", "2022", "Young Adult", "Tersedia"},
            {"25 years", "Omi Fatihah", "2024", "Science Fiction", "Tersedia"}
        };

        String[][] bukuPenulis = {
            // Judul, Penulis, Tahun, Genre, Status
            {"Laut Bercerita", "Leila S. Chudori", "2017", "Historical Fiction", "Tersedia"},
            {"Motherhood (Terjemahan)", "Minato Kanae", "2023", "Thriller Psychology", "Tersedia"},
            {"Hujan", "Tere Liye", "2016", "Science Fiction", "Tersedia"},
            {"Iyan Bukan Anak Tengah", "Armaraher", "2023", "Slice of Life", "Tersedia"},
            {"Empat Bianglala", "Misna Mika", "2017", "Teen Fiction/Friendship", "Tersedia"}
        };
        do {
            System.out.println("-----------------------------------");
            System.out.println("Selamat Datang di Perpustakaan Mini");
            System.out.println("             AL-FATIHAH            ");
            System.out.println("-----------------------------------");
            System.out.println("Daftar Jenis Buku");
            System.out.println("1. Buku Original Omi Fatihah");
            System.out.println("2. Buku Koleksi Novel Penulis");
            System.out.println("0. Keluar");
            System.out.println("-----------------------------------");
            System.out.print("Pilih: ");
            pilihan1 = input.nextInt();

            System.out.println();

            switch (pilihan1) {
                case 1:
                    do {
                        System.out.println("------------------------------------");
                        System.out.println("=== KOLEKSI ORIGINAL OMI FATIHAH ===");
                        System.out.println("------------------------------------");
                        for (int i = 0; i < bukuOriginal.length; i++) {
                            System.out.println((i+1) + ". " + bukuOriginal[i][0]);
                        }
                        System.out.println("0. Kembali");
                        System.out.println("------------------------------------");
                        System.out.print("Pilih: ");
                        pilihan2 = input.nextInt();

                        System.out.println();

                        if (pilihan2 > 0 && pilihan2 <= bukuOriginal.length) {
                            String[] buku1 = bukuOriginal[pilihan2 - 1];
                            System.out.println("Judul karya : " + buku1[0]);
                            System.out.println("Penulis     : " + buku1[1]);
                            System.out.println("Tahun       : " + buku1[2]);
                            System.out.println("Genre       : " + buku1[3]);
                            System.out.println("Status      : " + buku1[4]);

                            System.out.println();

                            if (buku1[4].equals("Tersedia")) {
                                System.out.print("Ingin meminjam buku ini? (y/n): ");
                                char jawab = input.next().charAt(0);
                                if (jawab == 'y' || jawab == 'Y') {
                                    buku1[4] = "Dipinjam";

                                    System.out.println();

                                    System.out.println("Buku berhasil dipinjam!");
                                } else {
                                    System.out.println("Kembali ke menu utama...");
                                    break;
                                }
                            } else {
                                System.out.print("Ingin mengembalikan buku ini? (y/n)");
                                char jawab = input.next().charAt(0);
                                if (jawab == 'y' || jawab == 'Y') {
                                    buku1[4] = "Tersedia";
                                    System.out.println("Buku berhasil dikembalikan!");
                                } else {
                                    System.out.println("Kembali ke menu utama...");
                                    break;
                                }
                            }

                        } else if (pilihan2 == 0) {
                            System.out.println("Kembali ke menu utama...\n");
                        } else {
                            System.out.println("Pilihan tidak valid!");
                        }
                        System.out.println();
                    } while (pilihan2 != 0);
                    break;
                case 2:
                    do {
                        System.out.println("------------------------------------");
                        System.out.println("===  KOLEKSI BUKU NOVEL PENULIS  ===");
                        System.out.println("------------------------------------");
                        for (int i = 0; i < bukuPenulis.length; i++) {
                            System.out.println((i+1) + ". " + bukuPenulis[i][0]);
                        }
                        System.out.println("0. Kembali");
                        System.out.println("------------------------------------");
                        System.out.print("Pilih: ");
                        pilihan3 = input.nextInt();

                        System.out.println();

                        if (pilihan3 > 0 && pilihan3 <= bukuPenulis.length) {
                            String[] buku2 = bukuPenulis[pilihan3 - 1];
                            System.out.println("Judul karya : " + buku2[0]);
                            System.out.println("Penulis     : " + buku2[1]);
                            System.out.println("Tahun       : " + buku2[2]);
                            System.out.println("Genre       : " + buku2[3]);
                            System.out.println("Status      : " + buku2[4]);

                            System.out.println();

                                if (buku2[4].equals("Tersedia")) {
                                System.out.print("Ingin meminjam buku ini? (y/n): ");
                                char jawab = input.next().charAt(0);
                                if (jawab == 'y' || jawab == 'Y') {
                                    buku2[4] = "Dipinjam";
                                    System.out.println("Buku berhasil dipinjam!");
                                } else {
                                    System.out.println("Kembali ke menu utama...");
                                    break;
                                }
                            } else {
                                System.out.println("Ingin mengembalikan buku ini? (y/n)");
                                char jawab = input.next().charAt(0);
                                if (jawab == 'y' || jawab == 'Y') {
                                    buku2[4] = "Tersedia";

                                    System.out.println();

                                    System.out.println("Buku berhasil dikembalikan!");
                                } else {
                                    System.out.println("Kembali ke menu utama...");
                                    break;
                                }
                            }

                        } else if (pilihan3 == 0) {
                            System.out.println("Kembali ke menu utama...");
                        } else {
                            System.out.println("Pilihan tidak valid!");
                        }
                        System.out.println();
                    } while (pilihan3 != 0);
                    break;
                case 0:
                    System.out.println("Terima kasih telah berkunjung ke Perpustakaan Mini AL-FATIHAH");    
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
                    break;
            }
            System.out.println();
        } while (pilihan1 != 0);

        input.close();
    }
}