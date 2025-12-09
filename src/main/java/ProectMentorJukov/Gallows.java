package ProectMentorJukov;

public class Gallows {

    public static void getGallows( int count) {
        switch (count) {
            case 10:
                System.out.println("\n\n\n\n\n\n|__");
                break;
            case 9:
                System.out.println("\n\n\n\n\n|\n|__");
                break;
            case 8:
                System.out.println("\n\n\n\n|\n|\n|__");
                break;
            case 7:
                System.out.println("\n\n\n|\n|\n|\n|__");
                break;
            case 6:
                System.out.println("\n\n|\n|\n|\n|\n|__");
                break;
            case 5:
                System.out.println("\n _____\n|\n|\n|\n|\n|__");
                break;
            case 4:
                System.out.println("\n _____\n|  |\n|\n|\n|\n|__");
                break;
            case 3:
                System.out.println("\n _____\n|  |\n|  O\n|\n|\n|__");
                break;
            case 2:
                System.out.println("\n _____\n|  |\n|  O\n| /|\\\n|\n|__");
                break;
            case 1:
                System.out.println("\n _____\n|  |\n|  O\n| /|\\\n| / \\\n|__");
                break;
        }
    }
}
