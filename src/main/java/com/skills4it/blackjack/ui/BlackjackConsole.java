package com.skills4it.blackjack.ui;

import com.skills4it.blackjack.enums.BettingOption;
import com.skills4it.blackjack.enums.PlayRank;
import com.skills4it.blackjack.enums.PlayerAction;
import com.skills4it.blackjack.model.Player;
import com.skills4it.blackjack.service.BlackjackGame;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BlackjackConsole {
    private static final Scanner scanner = new Scanner(System.in);
    private static final int MIN_PLAYERS = 2;
    private static final int MAX_PLAYERS = 6;

    public void starter() {
        printWelcome();

        int numberOfPlayers = askForNumberOfPlayers();
        List<String> playerNames = askForPlayerNames(numberOfPlayers);
        getBetAmount(numberOfPlayers);

        BlackjackGame game = new BlackjackGame(playerNames);
        game.dealStartingCards();

        playTurns(game);
        printResults(game);
    }
    private void showBetOption(){
        System.out.println("Choose your bet");
        System.out.println("1. SMALL - 100 chips");
        System.out.println("2. MEDIUM - 250 chips");
        System.out.println("3. LARGE - 500 chips");
        System.out.println("4. ALL_IN - 1000 chips");
    }

    private BettingOption getBetAmount(int numberOfPlayers){
        showBetOption();

        while (true) {
            try {

                System.out.print("Enter bet amount for all players.");
                int option = scanner.nextInt();
                scanner.nextLine();

                switch (option) {
                    case 1:
                        return BettingOption.SMALL;
                    case 2:
                        return BettingOption.MEDIUM;
                    case 3:
                        return BettingOption.LARGE;
                    case 4:
                        return BettingOption.ALL_IN;
                    default:
                        System.out.println("Pick the correct option.");
                        break;
                }
            }catch (Exception e){
                scanner.nextLine();
                System.out.println("Invalid Option!");
            }

        }
    }

    private void printWelcome() {
        System.out.println("================================");
        System.out.println("        Blackjack Demo");
        System.out.println("================================");
        System.out.println();
    }

    private int askForNumberOfPlayers() {
        while (true) {
            System.out.println("How many players are playing?");
            System.out.print("Enter a number between " + MIN_PLAYERS + " and " +
                    MAX_PLAYERS + ": ");
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("Input cannot be empty. Please enter a number.");
                continue;
            }
            try {
                int numberOfPlayers = Integer.parseInt(input);
                if (numberOfPlayers >= MIN_PLAYERS && numberOfPlayers <=
                        MAX_PLAYERS) {
                    return numberOfPlayers;
                }
                System.out.println("Please enter a number between " + MIN_PLAYERS +
                        " and " + MAX_PLAYERS + ".");
            } catch (NumberFormatException exception) {
                System.out.println("'" + input + "' is not a valid whole number.");
            }
        }

    }

    private List<String> askForPlayerNames(int numberOfPlayers) {
        List<String> names = new ArrayList<>();

        for (int i = 1; i <= numberOfPlayers; i++) {
            String name = askForSinglePlayerName(i, names);
            names.add(name);
        }

        return names;
    }

    private String askForSinglePlayerName(int playerNumber, List<String> nameList) {
        while (true) {
            System.out.print("Enter name for player " + playerNumber + ": ");
            String name = scanner.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("Name cannot be empty.");
                continue;
            }
            if (nameAlreadyExists(name, nameList)) {
                System.out.println("This name is already used. Please choose another name.");
                continue;
            }
            return name;
        }
    }

    private boolean nameAlreadyExists(String newName, List<String> nameList) {
        for (String name : nameList) {
            if (name.equalsIgnoreCase(newName)) return true;
        }
        return false;
    }


    private void playTurns(BlackjackGame game) {
        for (Player player : game.getPlayers()) {
            System.out.println();
            System.out.println(player.getName() + "'s turn");
            System.out.println(player);
            while (!player.isBust()) {
                PlayerAction action = askForPlayerAction();
                if (action == PlayerAction.STAY) {
                    break;
                }
                if (action == PlayerAction.HIT) {
                    game.hit(player);
                    System.out.println(player);
                }
            }
        }
    }

    private void printResults(BlackjackGame game) {
        System.out.println();
        System.out.println("================================");
        System.out.println("            Results");
        System.out.println("================================");

        for (Player player : game.getPlayers()) {
            System.out.println(player);
        }

        Player winner = game.determineWinner();
        if (winner != null) {
            winner.setRank(PlayRank.GOLD);
        }

        System.out.println();

        if (winner == null) {
            System.out.println("Everyone busted. There is no winner.");
        } else if (game.hasTieForWinningScore()) {
            System.out.println("There is a tie with " + winner.getScore() + " points.");
        } else {
            for (Player player : game.getPlayers()) {
                if (player.equals(winner)) {
                    System.out.println("Winner: " + winner.getName() + " with " + winner.getScore() + " points. Rank up to:" + winner.getRank());
                } else {
                    System.out.println("Defeated: " + player.getName() + " with 0 point. Current rank is:" + player.getRank());
                }
            }
        }
    }

    private PlayerAction askForPlayerAction() {
        while (true) {
            System.out.print("Hit or Stay? (h/s): ");
            String input = scanner.nextLine().trim().toLowerCase();
            switch (input) {
                case "h":
                case "hit":
                    return PlayerAction.HIT;
                case "s":
                case "stay":
                    return PlayerAction.STAY;
                default:
                    System.out.println("Please type h for Hit or s for Stay.");
            }
        }

    }

}
