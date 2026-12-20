import java.util.Scanner;

public class StrukdisPassCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan Kata Sandi: ");
        String pw = sc.nextLine();
        Mesin m = new Mesin();
        for (int i = 0; i < pw.length(); i++) {
            m.delta(pw.charAt(i));
            System.out.println(pw.charAt(i) + " -> " + m.state());
        }
        System.out.println(m.akhir() ? "ACCEPTED" : "REJECTED");
        int r = m.pool();
        int l = pw.length();
        if (r > 0) {
            double h = Komb.entropi(r, l);
            System.out.println("R = " + r + ", L = " + l);
            System.out.println("Ruang kemungkinan = " + Komb.ruang(r, l));
            System.out.println("Entropi = " + Math.round(h * 10) / 10.0 + " bit (" + Komb.tingkat(h) + ")");
            System.out.println("Waktu rata-rata = " + Komb.waktu(h, 1e10) + " detik");
        }
    }
}

class Mesin {
    boolean b1, b2, b3, b4; // kapital, kecil, angka, simbol (state awal 0000)
    int bit(boolean x) { return x ? 1 : 0; }
    // fungsi transisi: tiap karakter menyalakan satu bit
    void delta(char c) {
        if (c >= 'A' && c <= 'Z') b1 = true;
        else if (c >= 'a' && c <= 'z') b2 = true;
        else if (c >= '0' && c <= '9') b3 = true;
        else b4 = true;
    }
    String state() { return "(" + bit(b1) + "," + bit(b2) + "," + bit(b3) + "," + bit(b4) + ")"; }
    boolean akhir() { return b1 && b2 && b3 && b4; } // F = {(1,1,1,1)}
    // R = jumlah ukuran kelas karakter yang muncul
    int pool() {
        int r = 0;
        if (b1) r += 26;
        if (b2) r += 26;
        if (b3) r += 10;
        if (b4) r += 32;
        return r;
    }
}

class Komb {
    static double ruang(int r, int l) { return Math.pow(r, l); }
    static double entropi(int r, int l) { return l * Math.log(r) / Math.log(2); }
    static double waktu(double h, double v) { return Math.pow(2, h - 1) / v; }
    static String tingkat(double h) {
        if (h <= 28) return "sangat lemah";
        else if (h <= 36) return "lemah";
        else if (h <= 60) return "sedang";
        else if (h < 80) return "kuat";
        else return "sangat kuat";
    }
}
