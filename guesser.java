import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class guesser {
    public static List<event> events;

    public static void main(String[] args) {
        events = event.loadEvents();

        guessDecade();
    }

    public static void guessEvent() {
        Random rand = new Random();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Press ENTER to get a random event (or type 'exit'):");
            String input = scanner.nextLine();

            event randomEvent = events.get(rand.nextInt(events.size()));

            System.out.println("📅 " + randomEvent.start + " - " + randomEvent.end);

            System.out.println("Press ENTER to reveil (or type 'exit'):");
            input = scanner.nextLine();

            System.out.println("🧠 " + randomEvent.name);
            System.out.println();

            if (input.equals("exit")) {
                break;
            }
        }

        scanner.close();
    }

    public static void guessDecade() {
        Random rand = new Random();
        Scanner scanner = new Scanner(System.in);
    
        while (true) {
            System.out.println("Press ENTER to get an event (or type 'exit'):");
            String input = scanner.nextLine();
    
            if (input.equals("exit")) break;
    
            event randomEvent = events.get(rand.nextInt(events.size()));
    
            // Show event name FIRST
            System.out.println("🧠 Event: " + randomEvent.name);
            System.out.println("Guess the decade (e.g., 172 for 1720s):");
    
            String guessInput = scanner.nextLine();
    
            if (guessInput.equals("exit")) break;
    
            try {
                int guess = Integer.parseInt(guessInput);
    
                // Convert 172 → 1720
                int guessedDecadeStart = guess * 10;
    
                // Get actual decade
                int actualDecadeStart = (randomEvent.start / 10) * 10;
    
                if (guessedDecadeStart == actualDecadeStart) {
                    System.out.println("✅ Correct!");
                } else {
                    System.out.println("❌ Wrong!");
                    System.out.println("Correct decade: " + actualDecadeStart + "s");
                }
    
                // Reveal actual date AFTER guess
                System.out.println("📅 " + randomEvent.start + " - " + randomEvent.end);
                System.out.println();
    
            } catch (NumberFormatException e) {
                System.out.println("⚠️ Please enter a valid number like 172.");
            }
        }
    
        scanner.close();
    }
}