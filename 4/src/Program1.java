import java.util.Scanner;

public class Program1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Podaj ciąg znaków: ");
        String tekst = sc.nextLine();

        if (tekst.isEmpty()) {
            System.out.println("Nie podano tekstu.");
            return;
        }

        char ostatni = tekst.charAt(tekst.length() - 1);
        int licznik = 0;

        for (int i = 0; i < tekst.length(); i++) {
            if (tekst.charAt(i) == ostatni) licznik++;
        }

        System.out.println("Ostatni znak to '" + ostatni + "', występuje " + licznik + " razy.");
    }
}