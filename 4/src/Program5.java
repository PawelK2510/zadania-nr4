import java.util.Scanner;

public class Program5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Podaj wyrażenie: ");
        String expr = sc.nextLine();

        int licznik = 0;
        boolean blad = false;

        for (int i = 0; i < expr.length(); i++) {
            char c = expr.charAt(i);
            if (c == '(') licznik++;
            else if (c == ')') {
                licznik--;
                if (licznik < 0) {
                    blad = true;
                    break;
                }
            }
        }

        if (blad || licznik != 0)
            System.out.println("Błędne sparowanie nawiasów");
        else
            System.out.println("OK");
    }
}