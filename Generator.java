import java.util.Random;
import java.util.Scanner;

public class Generator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Pobranie długości PINu od użytkownika
        int pinLength;
        do {
            System.out.print("Wybierz długość PINu (4 lub 6): ");
            pinLength = scanner.nextInt();
        } while (pinLength != 4 && pinLength != 6);

        // Pobranie długości tokenu od użytkownika
        int tokenLength;
        do {
            System.out.print("Wybierz długość tokenu (12 lub 16): ");
            tokenLength = scanner.nextInt();
        } while (tokenLength != 12 && tokenLength != 16);

        // Generowanie PINu i tokenu
        String pin = generatePin(pinLength);
        String token = generateToken(tokenLength);

        System.out.println("Wygenerowany PIN (" + pinLength + " znaków): " + pin);
        System.out.println("Wygenerowany token (" + tokenLength + " znaków): " + token);

        scanner.close();
    }

    // Generowanie PINu o podanej długości (4 lub 6 cyfr, bez zera na początku)
    private static String generatePin(int length) {
        Random rand = new Random();
        StringBuilder pin = new StringBuilder();
        for (int i = 0; i < length; i++) {
            int digit = (i == 0) ? rand.nextInt(9) + 1 : rand.nextInt(10); // Bez zera na początku
            pin.append(digit);
        }
        return pin.toString();
    }

    // Generowanie tokenu o podanej długości (12 lub 16 znaków, mieszanka liter i cyfr)
    private static String generateToken(int length) {
        Random rand = new Random();
        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder token = new StringBuilder();
        for (int i = 0; i < length; i++) {
            token.append(characters.charAt(rand.nextInt(characters.length())));
        }
        return token.toString();
    }
    private static Random rand = new Random();
}
