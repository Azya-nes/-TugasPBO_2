package incremen;

public class Increment {
      public static void main(String[] args) {
        int x = 5;

        System.out.println("Nilai awal x = " + x);
        System.out.println("Hasil post-increment (x++) = " + (x++));
        System.out.println("Nilai x setelah post-increment = " + x);
        System.out.println("Hasil pre-increment (++x) = " + (++x));
        System.out.println("Nilai x setelah pre-increment = " + x);
    }
}