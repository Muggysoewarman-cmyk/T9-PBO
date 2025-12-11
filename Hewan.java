
package Tugas9;

class Hewan {
    int jumlahKaki;

    Hewan(int jumlahKaki) {
        this.jumlahKaki = jumlahKaki;
    }

    void info() {
        System.out.println("- hewan berkaki " + jumlahKaki);
    }
}

// Subclass
class DuaKaki extends Hewan {
    DuaKaki() { super(2); }
}

class EnamKaki extends Hewan {
    EnamKaki() { super(6); }
}

class EmpatKaki extends Hewan {
    EmpatKaki() { super(4); }
}

class DelapanKaki extends Hewan {
    DelapanKaki() { super(8); }
}

class Main1 {
    public static void main(String[] args) {
        System.out.println("Macam-macam hewan:");
        new DuaKaki().info();
        new EnamKaki().info();
        new EmpatKaki().info();
        new DelapanKaki().info();

        System.out.println("\nContoh hewan:");
        System.out.println("- hewan berkaki dua: kangguru, ayam, bebek, dll");
        System.out.println("- hewan berkaki enam: capung, nyamuk, kupu-kupu, dll");
        System.out.println("- hewan berkaki empat: kucing, anjing, kuda, dll");
        System.out.println("- hewan berkaki delapan: kepiting, belalang, laba-laba, dll");
    }
}
