import java.io.IOException;
import java.util.Scanner;

// TODO: I still not finish this

public class Exercise1024 {

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);

        int quantityWords = sc.nextInt();
        String[] words = new String[quantityWords];

        for (int i = 0; i < quantityWords; i++) {
            String word = sc.next();

            words[i] = encryptionAndInvert(word);
        }

        for (int i = 0; i < quantityWords; i++) {
            System.out.println(words[i]);
        }

        sc.close();
    }

    private static String encryptionAndInvert(String word) {
        int lengthWord = word.length();

        for (int i = 0; i < lengthWord; i++) {
            System.out.println(word.charAt(i));
        }
        return word;
    }
}