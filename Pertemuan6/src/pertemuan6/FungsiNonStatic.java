/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan6;

public class FungsiNonStatic {
    void kenalan(String nama){
        System.out.println("Namanya adalah = " +  nama);
    }
    public static void main(String[] args) {
        FungsiNonStatic kenal = new FungsiNonStatic();
        kenal.kenalan("Udin");
    }
}
