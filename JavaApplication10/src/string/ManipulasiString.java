package string;

public class ManipulasiString {
    public static void main(String[] args) {
        String a = "Saya Belajar Java";
        String b = "Saya Belajar Java";
        String hasilA = a.toLowerCase(); 
        String hasilB = b.toUpperCase();

        System.out.println("String a awal: " + a);
        System.out.println("Hasil a (toLowerCase): " + hasilA);
        System.out.println("String b awal: " + b);
        System.out.println("Hasil b (toUpperCase): " + hasilB);
    }
}