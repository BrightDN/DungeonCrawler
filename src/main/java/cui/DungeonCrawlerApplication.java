package cui;

import domain.GameController;
import dto.DungeonDTO;
import utils.Difficulty;

import java.util.Scanner;

public class DungeonCrawlerApplication {
    private final GameController gc;
    private final Scanner in = new Scanner(System.in);

    public DungeonCrawlerApplication(GameController gc) {
        this.gc = gc;
    }

    public void start() {
        showStartMenu();
    }

    private void showStartMenu() {
        while (true) {
            System.out.printf("=== Welcome to Dungeon Crawler ===%n%n");
            String chosenOption = chooseOption("Type in your choice", "start", "change difficulty", "exit");
            processChosenStartOption(chosenOption);
        }
    }

    private void processChosenStartOption(String chosenOption) {
        switch (chosenOption.toLowerCase()) {
            case "start" -> startGame();
            case "change difficulty" -> showDifficultyMenu();
            case "exit" -> exitApplication();
            default -> System.out.println("Something went wrong, please reboot the application");
        }
    }

    private void startGame() {
        clearConsole();
        // Message in case it takes longer than expected,
        // could happen when expanding the size or with slower devices
        System.out.println("Initializing game... Please wait");
        gc.initializeGame();

        clearConsole();

        gc.createPlayer(askName());
        runGame();

        System.exit(0);
    }

    private void runGame() {
        boolean hasGameEnded = false;
        while (hasGameEnded) {
            DungeonDTO dungeon = gc.getUnconqueredDungeon();
            System.out.printf("You have entered the %s, with a size of %dx%d%n",
                    dungeon.name(),
                    dungeon.size(),
                    dungeon.size());

            if (gc.getUnconqueredDungeonsCount() == 0 || gc.isPlayerAlive()) hasGameEnded = true;
        }

    }

    private void showDifficultyMenu() {
        clearConsole();
        System.out.printf("%n=== The current difficulty is: %s ===%n%n", gc.getDifficulty().name());
        Difficulty[] allDifficulties = gc.getAllDifficulty();
        String[] difficulties = new String[allDifficulties.length];
        for (int i = 0; i < difficulties.length; i++) {
            difficulties[i] = allDifficulties[i].name();
        }
        String choice = chooseOption("Type the difficulty you wish to select", difficulties);
        gc.setDifficulty(Difficulty.valueOf(choice.toUpperCase()));
        System.out.printf("=== You've successfully set the difficulty to %s ===%n", choice.toLowerCase());
    }

    private void exitApplication() {
        System.out.println("Thank you for visiting! See you next time!");
        System.exit(0);
    }

    private String chooseOption(String preText, String... options) {
        if (options.length == 0) throw new IllegalArgumentException("Empty list of options is used");
        if (options.length == 1) return options[0];

        boolean validChoice = false;
        String choice;
        do {
            if (preText != null && !preText.isBlank()) {
                System.out.printf("%n>> %s <<%n", preText);
            }
            for (String option : options) {
                System.out.println(option);
            }
            System.out.print("Your choice > ");
            choice = in.nextLine();
            if (choice == null || choice.isBlank()) {
                System.out.printf("%n ! Cannot process an empty option, please try again. !%n");
                continue;
            }

            for (String option : options) {
                if (option == null || option.isBlank()) continue;
                if (option.equalsIgnoreCase(choice)) {
                    validChoice = true;
                    break;
                }
            }

            if (!validChoice) System.out.printf("%n! Invalid or unknown choice, please try again !%n");
        } while (!validChoice);

        return choice;
    }

    private String askName() {
        clearConsole();
        String name;
        while (true) {
            System.out.print("What's your name? > ");
            name = in.nextLine();
            if (name != null && !name.isBlank()) break;
            System.out.println("! Invalid name, please try again !");
        }
        return name;
    }

    private void clearConsole() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }
}
