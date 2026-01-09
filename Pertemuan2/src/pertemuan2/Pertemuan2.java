package pertemuan2;

//Scanner => ngambil input
import java.util.Scanner;
//BufferReader -> ngambil dari keyboard, file sama jaringan
//(Pake throws IOException di sebelah argumen)
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

//import -> Object

public class Pertemuan2 {

    public static void main(String[] args) throws IOException{
        // Input Output( Class Scanner & BufferReader & console)
        // Scanner
//        Scanner scan = new Scanner(System.in);
        String nama;
        int umur;
//
//        System.out.print("Input Name : ");
//        nama = scan.nextLine();
//        System.out.print("Berapa Umur Kamu " + nama + " : ");
//        umur = scan.nextInt();
//        System.out.println("Umur " + nama + " Adalah " + umur);
//        System.out.println(scan.nextLine());
        
        
        //BufferReader        
        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(isr);
        
        System.out.print("Namamu : ");
        nama = br.readLine();
        System.out.print("Umur mu berapa " + nama + "");
        umur = Integer.parseInt(br.readLine());
        System.out.println("Halo " + umur);
    }
}
