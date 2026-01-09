
package pertemuan2;
import java.util.Scanner;

/**
 *
 * @author Lenovo
 */
public class Tugas2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        String nama, jurusan;
        int umur;
        double ipk;
        boolean aktif;
        
        System.out.print("Masukkan nama mahasiswa; ");
        nama = scan.nextLine();
        
        System.out.print("Masukkan jurusan: ");
        jurusan =  scan.nextLine();
        
        System.out.print("Masukkan umur: ");
        umur = scan.nextInt();
        
        System.out.print("Masukkan IPK: ");
        ipk = scan.nextDouble();
        
        System.out.print("Apakah mahasiswa aktif? (true/false)");
        aktif = scan.nextBoolean();
        
        System.out.println("DATA MAHASISWA");
        System.out.println("Nama : " + nama);
        System.out.println("Jurusan : " + jurusan);
        System.out.println("Umur : " + umur);
        System.out.println("Ipk : " + ipk);
        System.out.println("Status : " + (aktif ? "Aktif" : "Tidak Aktif"));
    }
}
