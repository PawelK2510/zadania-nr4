import java.util.Scanner;

public class Program3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Podaj ciąg znaków: ");
        String tekst = sc.nextLine();

        String oczyszczony = tekst.replaceAll("\\s+", "").toLowerCase();
        String odwrocony = new StringBuilder(oczyszczony).reverse().toString();

        if (oczyszczony.equals(odwrocony))
            System.out.println("Ciąg jest palindromem.");
        else
            System.out.println("Ciąg nie jest palindromem.");
    }
}