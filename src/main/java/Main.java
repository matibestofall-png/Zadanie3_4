import java.math.BigInteger;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Podaj n (liczba całkowita >= 0): ");
        int n;
        try {
            n = Integer.parseInt(sc.nextLine().trim());
        } catch (Exception e) {
            System.out.println("Niepoprawne wejście. Używam n = 0.");
            n = 0;
        }

        if (n < 0) {
            System.out.println("Silnia nie jest zdefiniowana dla n < 0.");
            sc.close();
            return;
        }

        BigInteger result = BigInteger.ONE;
        for (int i = 2; i <= n; i++) result = result.multiply(BigInteger.valueOf(i));

        System.out.println(n + "! = " + result.toString());
        sc.close();
    }
}
