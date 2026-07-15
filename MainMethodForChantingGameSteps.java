import java.util.Scanner;

/**
 * This template includes the set of steps
 * that can guide you to complete your lab tasks
 * for the chanting game.
 */
public class MainMethodForChantingGameSteps {

    public static void main(String[] args) {
        ListInterface<Integer> players = null;
        ListInterface<String> chant = null;

        System.out.println("±±±±±±±±±±±±±±±±±±±±±±±±±±±±±±±±±");
        System.out.println("Welcome to the Chanting Game!");
        System.out.println("±±±±±±±±±±±±±±±±±±±±±±±±±±±±±±±±±");

        int maxNoPlayers = 0;
        int start = 1;

        Scanner scanner = new Scanner(System.in);
        while (true) {
            try {
                System.out.print("Enter the number of players (at least 2): ");
                maxNoPlayers = Integer.parseInt(scanner.nextLine().trim());
                if (maxNoPlayers >= 2) {
                    break;
                }
                System.out.println("Please enter a number of at least 2.");
            } catch (NumberFormatException error) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }

        players = new Array_List<>();
        for (int player = 1; player <= maxNoPlayers; player++) {
            players.add(player);
        }

        chant = readChantFromUser(scanner);

        while (players.getLength() > 1) {
            start = playChant(players, chant, start);
            System.out.println("Current players: " + players);
        }

        System.out.println("The winner is player " + players.getEntry(1) + "!");
        scanner.close();
    }

    /**
     * Perform the chant and eliminate players from the list.
     */
    public static int playChant(ListInterface<Integer> players, ListInterface<String> chant, int start) {
        if (players.isEmpty() || chant.isEmpty()) {
            return start;
        }

        int lastSpeakerIndex = start;

        for (int index = 1; index <= chant.getLength(); index++) {
            int adjustedStart = start;
            if (adjustedStart > players.getLength()) {
                adjustedStart = 1;
            }

            int currentPlayer = players.getEntry(adjustedStart);
            String currentWord = chant.getEntry(index);
            System.out.println("Player " + currentPlayer + " says: " + currentWord);
            lastSpeakerIndex = adjustedStart;
            start = adjustedStart + 1;
        }

        if (players.getLength() > 0) {
            if (start > players.getLength()) {
                start = 1;
            }

            int eliminatedPlayer = players.getEntry(lastSpeakerIndex);
            String lastWord = chant.getEntry(chant.getLength());
            System.out.println("Player " + eliminatedPlayer + " says the last chant word '" + lastWord + "' and is eliminated.");
            players.remove(lastSpeakerIndex);

            start = lastSpeakerIndex;
            if (start > players.getLength()) {
                start = 1;
            }
        }

        return start;
    }

    /**
     * Read the chant input from the user and create a list of chant words.
     *
     * @return The list of chant words.
     */
    private static ListInterface<String> readChantFromUser(Scanner scanner) {
        ListInterface<String> chant = new Array_List<>();

        try {
            System.out.print("Enter a chant (words separated by spaces): ");
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                String[] words = input.split("\\s+");
                for (String word : words) {
                    chant.add(word);
                }
            }
        } catch (Exception error) {
            System.out.println("Unable to read the chant. Using a default chant.");
        }

        if (chant.isEmpty()) {
            chant.add("chant");
        }

        return chant;
    }
}
