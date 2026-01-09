package pertemuan3;

import java.util.Scanner;

public class Tugas3 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nama tim kamu: ");
        String tim = input.nextLine();

        System.out.print("Masukkan jumlah poin kamu: ");
        int poin = input.nextInt();

        if ((tim.equalsIgnoreCase("Mu") || tim.equalsIgnoreCase("madrid")) && poin >= 100) {
            System.out.println("WaW! Kamu ikut turnamen sebagai perwakilan tim " + tim + " dengan " + poin + " poin.");
        } else if ((tim.equalsIgnoreCase("Mu") || tim.equalsIgnoreCase("madrid")) && poin < 100) {
            System.out.println("Aduh sayang sekali, poin kamu masih kurang untuk masuk turnamen.");
        } else if (!(tim.equalsIgnoreCase("Mu") || tim.equalsIgnoreCase("madrid")) && poin >= 100) {
            System.out.println("Kamu punya cukup poin, tapi tim kamu ga terdaftar di turnamen.");
        } else {
            System.out.println("Maaf kamu tidak memenuhi syarat untuk masuk ke turnamen xxx.");
        }

    }
}
