package quiz;

import java.util.Scanner;

public class Quiz {

    double luasSegi(int a, int t) {
        double hasil = 0.5 * a * t;
        return hasil;
    }

    void luasSeg(int a, int t) {
        double hasil = 0.5 * a * t;
        System.out.println("Alasnya : " + a);
        System.out.println("Tingginya : " + t);
        System.out.println("Procedure - " + hasil);

    }

    public static void main(String[] args) {
        Quiz jumlah = new Quiz();
        Scanner input = new Scanner(System.in);
        System.out.print("Berapa Alasnya ? ");
        int alas = input.nextInt();
        System.out.print("Berapa Tinnginya ? ");
        int tinggi = input.nextInt();
        jumlah.luasSeg(alas, tinggi);

//        ------------------------
        System.out.println("Funsgi - " + jumlah.luasSegi(alas, tinggi));

    }

}
