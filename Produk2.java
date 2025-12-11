package Tugas9;

class Produk2 {
    String judul;
    String penulis;

    public Produk2(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    String getInfoProduk() {
        return "Judul: " + judul + ", Penulis: " + penulis;
    }
}

class Komik2 extends Produk2 {
    int jumlahHalaman;

    public Komik2(String judul, String penulis, int jumlahHalaman) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    String getInfoProduk() {
        return super.getInfoProduk() + ", Halaman: " + jumlahHalaman;
    }
}

class Games2 extends Produk2 {
    int waktuMain;

    public Games2(String judul, String penulis, int waktuMain) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    String getInfoProduk() {
        return super.getInfoProduk() + ", Waktu main: " + waktuMain + " jam";
    }
}

class Main6 {
    public static void main(String[] args) {
        Komik2 komik = new Komik2("One Piece", "Oda", 900);
        Games2 game = new Games2("GTA V", "Rockstar", 120);

        System.out.println(komik.getInfoProduk());
        System.out.println(game.getInfoProduk());
    }
}