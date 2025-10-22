package Tugas8;

import java.util.Scanner;
import models.Book;

public class tugas8 {
   public tugas8() {
   }

   public static void main(String[] args) {
      Scanner input = new Scanner(System.in);
      Book[] koleksi = new Book[]{
         new Book("Cara memasak", "Raihan", "1930", false),
         new Book("Bumi Manusia", "Pramoedya Ananta Toer", "1980", false),
         new Book("Laskar Pelangi", "Andrea Hirata", "2005", false),
         new Book("Filosofi Teras", "Henry Manampiring", "2018", false),
         new Book("Madilog", "Tan Malaka", "1943", false)
      };

      int pilihan;
      do {
         System.out.println("\n===== SISTEM PERPUSTAKAAN =====");
         System.out.println("1. Lihat semua Book");
         System.out.println("2. Cari Book berdasarkan judul");
         System.out.println("3. Pinjam Book");
         System.out.println("4. Kembalikan Book");
         System.out.println("0. Keluar");
         System.out.print("Pilih menu: ");
         pilihan = input.nextInt();
         input.nextLine();

         switch (pilihan) {
            case 0:
               System.out.println("Keluar dari sistem...");
               break;

            case 1:
               System.out.println("\n--- Daftar Book ---");
               for (Book b : koleksi) {
                  b.tampilkanDataBuku();
               }
               System.out.println("\nTekan enter untuk melanjutkan...");
               input.nextLine();
               break;

            case 2:
               System.out.print("Masukkan judul Book yang dicari: ");
               String cari = input.nextLine();
               boolean ditemukan = false;

               for (Book b : koleksi) {
                  if (b.judul.equalsIgnoreCase(cari)) {
                     b.tampilkanDataBuku();
                     ditemukan = true;
                     break;
                  }
               }

               if (!ditemukan) {
                  System.out.println("Buku tidak ditemukan");
               }
               break;

            case 3:
               System.out.print("Masukkan judul Book yang ingin dipinjam: ");
               String pinjam = input.nextLine();
               boolean ditemukanPinjam = false;

               for (Book b : koleksi) {
                  if (b.judul.equalsIgnoreCase(pinjam)) {
                     if (!b.isBooked) {
                        b.isBooked = true;
                        System.out.println("Berhasil meminjam buku \"" + b.judul + "\"");
                     } else {
                        System.out.println("Maaf, buku \"" + b.judul + "\" sedang dipinjam.");
                     }
                     ditemukanPinjam = true;
                     break;
                  }
               }

               if (!ditemukanPinjam) {
                  System.out.println("Buku tidak ditemukan.");
               }
               break;

            case 4:
               System.out.print("Masukkan judul Book yang dikembalikan: ");
               String kembali = input.nextLine();
               boolean ditemukanKembali = false;

               for (Book b : koleksi) {
                  if (b.judul.equalsIgnoreCase(kembali)) {
                     if (b.isBooked) {
                        b.isBooked = false;
                        System.out.println("Terima kasih telah mengembalikan buku \"" + b.judul + "\"");
                     } else {
                        System.out.println("Buku \"" + b.judul + "\" belum dipinjam.");
                     }
                     ditemukanKembali = true;
                     break;
                  }
               }

               if (!ditemukanKembali) {
                  System.out.println("Buku tidak ditemukan.");
               }
               break;

            default:
               System.out.println("Pilihan tidak valid!");
         }
      } while (pilihan != 0);

      input.close();
   }
}
