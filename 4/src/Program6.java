import java.util.Scanner;

public class Program6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Podaj łańcuch znaków do zaszyfrowania: ");
        String tekst = sc.nextLine().toLowerCase();

        System.out.print("Podaj przesunięcie: ");
        int n = sc.nextInt();

        StringBuilder wynik = new StringBuilder();

        for (int i = 0; i < tekst.length(); i++) {
            char c = tekst.charAt(i);
            if (c == ' ') {
                wynik.append(' ');
            } else if (c >= 'a' && c <= 'z') {
                int kod = (c - 'a' + n) % 26;
                if (kod < 0) kod += 26;
                wynik.append((char) ('a' + kod));
            }
        }

        System.out.println("Zaszyfrowany tekst: " + wynik);
    }
}