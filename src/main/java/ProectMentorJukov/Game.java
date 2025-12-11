package ProectMentorJukov;

import java.util.Scanner;

public class Game {

    public static void main(String[] args) {

        while (true) {
            System.out.println("Выберите действие и введите соответствующее число:" +
                    " \n1.Начать игру \n2.Выйти из приложения.");

            Scanner scanner = new Scanner(System.in);
            int number = scanner.nextInt();

            if (number == 1) {
                System.out.println("Игра началась! \n" +
                        "Вам нужно отгадать загаданное слово.");
                Guess guess = new Guess();
                RandomWord randomWord = new RandomWord();
                guess.gameResultGuess(randomWord.getWord());
            } else if (number == 2) {
                System.out.println("До скорой встречи!");
                break;
            }
        }
    }
}
