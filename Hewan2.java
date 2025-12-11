
package Tugas9;

class Hewan2 {
    String nama;

    public Hewan2(String nama) {
        this.nama = nama;
    }

    void makan() {
        System.out.println(nama + " sedang makan...");
    }
}

class Kucing extends Hewan2 {

    public Kucing(String nama) {
        super(nama);
    }

    String display() {
        return "Nama hewan: " + nama;
    }
}

class Main4 {
    public static void main(String[] args) {
        Kucing k = new Kucing("Miko");
        k.makan();
        System.out.println(k.display());
    }
}
