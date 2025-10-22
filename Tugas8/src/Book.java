public class Book {
    public String judul;
    public String penulis;
    public String tahun;
    public boolean isBooked;

    public Book(String judul, String penulis, String tahun, boolean isBooked) {
        this.judul = judul;
        this.penulis = penulis;
        this.tahun = tahun;
        this.isBooked = isBooked;
    }

    public void tampilkanDataBuku() {
        System.out.println("Judul: " + judul);
        System.out.println("Penulis: " + penulis);
        System.out.println("Tahun Terbit: " + tahun);
        System.out.println(isBooked ? "Sedang dipinjam." : "Belum dipinjam.");
    }
}
