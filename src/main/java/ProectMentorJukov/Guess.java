package ProectMentorJukov;

import java.util.ArrayList;
import java.util.Scanner;

public class Guess {

    public void gameResultGuess(String word) {
        char[] lettersWord = word.toCharArray();
        ArrayList<Character> lettersUsed = new ArrayList<>(); // использованные буквы
        ArrayList<Character> lettersGuessed = new ArrayList<>(10); // зашифрованное слово
        for (int i = 0; i < lettersWord.length; i++) {
            lettersGuessed.add('*');
        }

        int count = 10;
        while (count >= 0) {
            if (count == 0) {
                System.out.println("Вы проиграли!");
                break;
            }

            for (Character c : lettersGuessed) {
                System.out.print(c);
            }

            //виселица
            Gallows gallows = new Gallows();
            gallows.getGallows(count);

            System.out.println("\nВозможно ошибиться " + count + " раз");
            System.out.println("Буквы,которые использованы: ");
            for (Character c : lettersUsed) {
                System.out.print(" " + c);
            }
                System.out.println("\nВведите букву:");
                Scanner scanner = new Scanner(System.in);
                char letter = scanner.nextLine().charAt(0);
                lettersUsed.add(letter);

                boolean guessed = false;
                for (int j = 0; j < lettersWord.length; j++) {
                    if (lettersWord[j] == letter) {
                        lettersGuessed.set(j, letter);
                        guessed = true;
                    }
                }
                if (guessed) {
                    System.out.println("Угадал!");
                } else {
                    count--;
                    System.out.println("Не угадал!");
                }

                if (!lettersGuessed.contains('*')) {
                    System.out.println("УРА! СЛОВО ОТГАДАНО!");
                    break;
                }
        }
    }
}

