
package Tugas9;

class Segitiga {
    protected double alas;
    protected double tinggi;

    public Segitiga(double alas, double tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }

    protected double hitungLuas() {
        return 0.5 * alas * tinggi;
    }
}

class Main2 {
    public static void main(String[] args) {
        Segitiga s = new Segitiga(10, 8);
        System.out.println("Luas Segitiga = " + s.hitungLuas());
    }
}