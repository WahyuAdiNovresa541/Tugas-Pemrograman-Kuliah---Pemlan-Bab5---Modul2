/* Wahyu Adi Novresa - 255150707111003 */
package StaticMethod;
public class aritmatika {
    public void hitungPenjumlahan(int a,int b) { // Method Non-Static - Method nya harus di panggil melalui objek.
        int nilai = a + b;
        System.out.println("nilai penjumlahan adalah : " + nilai);
        hitungPerkalian(a, b);
    }

    public static void hitungPerkalian(int a, int b) { // Method Static - Method bisa dipanggil langsung lewat nama Class.
        int nilai = a * b;
        System.out.println("nilai perkalian adalah : "+nilai);
    }

    public static void hitungPengurangan(int a, int b) {
        int nilai = a - b;
        System.out.println("nilai pengurangan adalah : " + nilai);
    }

    public double hitungPembagian(String nil1, String nil2) {
        double a = Double.parseDouble(nil1); // Diubah dari String menjadi Double.
        double b = Double.parseDouble(nil2);
        double hasil = a / b;
        return hasil;
    }
}
