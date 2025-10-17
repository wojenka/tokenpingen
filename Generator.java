import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);

        int pinLength;
        do {
            System.out.print("Wybierz długość PINu (4 lub 6): ");
            pinLength = scanner.nextInt();
        } while (pinLength != 4 && pinLength != 6);

        int tokenLength;
        do {
            System.out.print("Wybierz długość tokenu (12 lub 16): ");
            tokenLength = scanner.nextInt();
        } while (tokenLength != 12 && tokenLength != 16);

        String pin = generatePin(pinLength);
        String token = generateToken(tokenLength);

        System.out.println("Czy wyświetlić pin i token w terminalu? (t/n)");
        String odp = scanner.next();
        if (odp.equals("t")) print(pinLength,tokenLength, pin, token);
        System.out.println("Czy zapisać pin i token do pliku? (t/n)");
        String odpZapis = scanner.next();
        if (odpZapis.equals("t")){
            saveToFile(pin,token);
        }

        scanner.close();
    }

    private static String generatePin(int length) {
        Random rand = new Random();
        StringBuilder pin = new StringBuilder();
        for (int i = 0; i < length; i++) {
            int digit = (i == 0) ? rand.nextInt(9) + 1 : rand.nextInt(10);
            pin.append(digit);
        }
        return pin.toString();
    }

    private static String generateToken(int length) {
        Random rand = new Random();
        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder token = new StringBuilder();
        for (int i = 0; i < length; i++) {
            token.append(characters.charAt(rand.nextInt(characters.length())));
        }
        return token.toString();
    }
    public static void saveToFile(String pin, String token) throws IOException {
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream("dane.txt"), StandardCharsets.UTF_8));
        writer.write("PIN: "+pin+"\nTOKEN: "+ token);
        writer.close();
    }
    public static void print(int pinLength, int tokenLength, String pin, String token){
        System.out.println("Wygenerowany PIN: " + pin);
        System.out.println("Wygenerowany token: " + token);
    }
}
