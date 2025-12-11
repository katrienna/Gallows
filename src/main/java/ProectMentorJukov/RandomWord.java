package ProectMentorJukov;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;

public class RandomWord {

    private String PATH = "D:\\MentorJukov\\Gallows\\src\\main\\resources\\slova.txt";

    private ArrayList<String> read() {
        ArrayList<String> words = new ArrayList<>(3500);
        try (BufferedReader reader = new BufferedReader(new FileReader(PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                words.add(line);
            }
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
        return words;
    }

    private String getRandomWord(ArrayList<String> words) {
        Random random = new Random();
        int position = random.nextInt(words.size() -1);
        return words.get(position);
    }

    public  String getWord () {
        RandomWord randomWord = new RandomWord();
        return randomWord.getRandomWord(randomWord.read());
    }
}
