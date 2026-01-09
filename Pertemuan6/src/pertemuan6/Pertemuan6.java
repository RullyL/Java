package pertemuan6;

import java.util.Scanner;

public class Pertemuan6 {

//    Procedure
    static void namaMhs(String nama) {
        System.out.println("Namanya " + nama);
    }

//    Function -> pake return
    static int luasPersegi(int s) {
        int hasil = s * s;
        System.out.println(hasil);
        return hasil;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
//        Procedure
        String nama = input.nextLine();
        namaMhs(nama);

//        Func
        System.out.println("Berapa sisinya ");
        int sisi = input.nextInt();
        luasPersegi(sisi);
        //        Class
        Class m1 = new Class();
        m1.namaMhs();
    }

}
