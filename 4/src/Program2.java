import java.util.Scanner;

public class Program2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Podaj ciąg znaków: ");
        String tekst = sc.nextLine();

        String odwrocony = new StringBuilder(tekst).reverse().toString();
        System.out.println("Odwrócony ciąg: " + odwrocony);
    }
}