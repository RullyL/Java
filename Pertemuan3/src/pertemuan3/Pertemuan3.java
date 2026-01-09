package pertemuan3;

import java.util.Scanner;

public class Pertemuan3 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
//        //Aritmatika
//        int a;
//        int b;
//        int hasil;
//
//        System.out.print("Masukan a : ");
//        a = scan.nextInt();
//        System.out.print("Masukan b : ");
//        b = scan.nextInt();
//        hasil = a % b;
//
//        System.out.println("Hasilnya : " + hasil);
//
//        //Assigment(= += -= *=)
//        int c = 12;
//        int d = 6;
//
//        c %= d;
//        System.out.println("Hasil nya " + c);
//
//        //Comparison(> < >= <= != )
//        boolean hasilComp;
//
//        hasilComp = c >= d;
//        System.out.println(hasilComp);

        //Percabangan
//        String nama;
//        System.out.print("Siapakah Anda ? ");
//        nama = scan.nextLine();
//        
//        if ("Ohim".equalsIgnoreCase(nama)) {
//            System.out.println("Halo " + nama);
//            System.out.print("Berapa Nilai " + nama + " ");
//            int nilai;
//            nilai = scan.nextInt();
//            if (nilai >= 60) {
//                System.out.println("Kamu lulus " + nama);
//            } else {
//                System.out.println("Kamu Ga Lulus " + nama);
//            }
//        } else {
//            System.out.println("Siapa anda " + nama);
//        }
        int nilai;
        System.out.print("Berapa Nilai anda ? ");
        nilai = scan.nextInt();
        if (nilai >= 90 || nilai >= 100) {
            System.out.println("A");
        } else if (nilai >= 80 && nilai <= 89) {
            System.out.println("B");
        } else if (nilai >= 60 || nilai >= 79) {
            System.out.println("C");
        } else if (nilai >= 40 && nilai <= 59) {
            System.out.println("D");
        } else {
            System.out.println("E");
        }

    }

}
