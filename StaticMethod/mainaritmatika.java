/* Wahyu Adi Novresa - 255150707111003 */
package StaticMethod;
import java.util.Scanner;
public class mainaritmatika {
        public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("masukkan nilai 1 : ");
            int nil1 = scan.nextInt();
        System.out.print("masukkan nilai 2 : ");
            int nil2 = scan.nextInt();

        //memanggil method static
        aritmatika.hitungPengurangan(nil1, nil2);
        System.out.print("masukkan nilai 1 : ");
            nil1  = scan.nextInt();
        System.out.print("masukkan nilai 2 : ");
            nil2 = scan.nextInt();

        //memanggil method static
        aritmatika.hitungPerkalian(nil1, nil2);
        System.out.print("masukkan nilai 1 : ");
            int value1  = scan.nextInt();
        System.out.print("masukkan nilai 2 : ");
            int value2 = scan.nextInt();
        
        //memanggil method Pembagian
        System.out.print("masukkan nilai pembagi 1 : ");
            String n1 = scan.next();
        System.out.print("masukkan nilai pembagi 2 : ");
            String n2 = scan.next();
        aritmatika p = new aritmatika();
        double hasil = p.hitungPembagian(n1, n2);
        System.out.println("Hasil pembagian adalah : " + hasil);

        //memanggil method NONstatic harus melalui objek
        aritmatika a = new aritmatika(); // Pembuatan objek menjadi 'a'.
        a.hitungPenjumlahan(value1, value2);
    }
}
