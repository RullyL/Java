/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pertemuan5;
import java.util.Scanner;

/**
 *
 * @author Lenovo
 */
public class Pertemuan5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] nilai = new int[5]; // array untuk menyimpan 5 nilai

        for (int i = 0; i < nilai.length; i++) {
            System.out.print("Masukkan nilai : ");
            nilai[i] = input.nextInt();
        }

        System.out.println();
        for (int i = 0; i < nilai.length; i++) {
            System.out.print(nilai[i] + " ");
        }
    }
    
}
