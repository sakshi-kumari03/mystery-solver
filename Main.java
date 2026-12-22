import model.Case;
import model.Detective;
import model.Suspect;
import service.CaseInvestigation;
import service.CaseManager;
import service.Investigation;
import ui.ConsoleUI;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static CaseManager manager = new CaseManager();

    public static void main(String[] args) {

        ConsoleUI.banner();
        String name = readText("Enter detective name: ");
        Detective detective = new Detective(name);
        System.out.println();
        detective.displayRole();

        int choice;
        do {
            showMenu();
            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    manager.viewCases();
                    break;

                case 2: {
                    Case c = pickCase();
                    if (c != null) {
                        Investigation inv = new CaseInvestigation(detective, c);
                        inv.investigate();
                    }
                    break;
                }

                case 3: {
                    Case c = pickCase();
                    if (c != null) {
                        manager.viewSuspects(c.getCaseId());
                    }
                    break;
                }

                case 4: {
                    Case c = pickCase();
                    if (c != null) {
                        manager.viewClues(c.getCaseId());
                    }
                    break;
                }

                case 5: {
                    Case c = pickCase();
                    if (c != null) {
                        if (c.getStatus().equals(Case.SOLVED)) {
                            ConsoleUI.info("This case is already solved.");
                        } else {
                            manager.viewSuspects(c.getCaseId());
                            String answer = readText("Enter suspect name or ID: ");
                            if (manager.submitAccusation(detective, c, answer)) {
                                detective.setCasesSolved(detective.getCasesSolved() + 1);
                            }
                        }
                    }
                    break;
                }

                case 6:
                    manager.viewCases(Case.SOLVED);
                    break;

                case 7:
                    addNewCase();
                    break;

                case 8:
                    ConsoleUI.success("Goodbye, Detective " + name + "!");
                    break;

                case 9:
                    deleteCase();
                    break;

                default:
                    ConsoleUI.error("Invalid choice. Please enter 1 to 9.");
            }

        } while (choice != 8);
    }

    static void showMenu() {
        ConsoleUI.heading("MAIN MENU");
        ConsoleUI.menuItem(1, "View All Cases");
        ConsoleUI.menuItem(2, "Investigate a Case");
        ConsoleUI.menuItem(3, "View Suspects");
        ConsoleUI.menuItem(4, "View Clues");
        ConsoleUI.menuItem(5, "Submit Accusation");
        ConsoleUI.menuItem(6, "View Solved Cases");
        ConsoleUI.menuItem(7, "Add a New Case");
        ConsoleUI.menuItem(8, "Exit");
        ConsoleUI.menuItem(9, "Delete a Case");
        ConsoleUI.line();
    }

    static Case pickCase() {
        int id = readInt("Enter case ID: ");
        Case c = manager.getCaseById(id);
        if (c == null) {
            ConsoleUI.error("No case found with ID " + id);
        }
        return c;
    }

    static void addNewCase() {
        ConsoleUI.heading("ADD A NEW CASE");
        String title = readText("Case title: ");
        String description = readText("Case description: ");

        int suspectCount = readIntInRange("How many suspects (2-5)? ", 2, 5);
        ArrayList<Suspect> suspects = new ArrayList<>();
        for (int i = 1; i <= suspectCount; i++) {
            String suspectName = readText("Suspect " + i + " name: ");
            String details = readText("Suspect " + i + " details: ");
            suspects.add(new Suspect(suspectName, details));
        }

        String culprit = null;
        while (culprit == null) {
            String input = readText("Who is the culprit (must match a suspect name)? ");
            for (Suspect s : suspects) {
                if (s.getName().equalsIgnoreCase(input)) {
                    culprit = s.getName();
                }
            }
            if (culprit == null) {
                ConsoleUI.error("The culprit must be one of the suspects you entered.");
            }
        }

        int clueCount = readIntInRange("How many clues (1-5)? ", 1, 5);
        ArrayList<String> clues = new ArrayList<>();
        for (int i = 1; i <= clueCount; i++) {
            clues.add(readText("Clue " + i + ": "));
        }

        Case newCase = new Case(title, description, culprit);
        if (manager.addCase(newCase, suspects, clues)) {
            ConsoleUI.success("Case added successfully!");
        } else {
            ConsoleUI.error("Could not add the case.");
        }
    }

    static void deleteCase() {
        Case c = pickCase();
        if (c == null) {
            return;
        }
        String answer = readText("Delete '" + c.getTitle() + "'? Type yes to confirm: ");
        if (answer.equalsIgnoreCase("yes")) {
            if (manager.deleteCase(c.getCaseId())) {
                ConsoleUI.success("Case deleted.");
            } else {
                ConsoleUI.error("Could not delete the case.");
            }
        } else {
            ConsoleUI.info("Delete cancelled.");
        }
    }

    static int readInt(String message) {
        while (true) {
            System.out.print(ConsoleUI.color(ConsoleUI.YELLOW, message));
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                ConsoleUI.error("Please enter a valid number.");
            }
        }
    }

    static int readIntInRange(String message, int min, int max) {
        while (true) {
            int n = readInt(message);
            if (n >= min && n <= max) {
                return n;
            }
            ConsoleUI.error("Please enter a number from " + min + " to " + max + ".");
        }
    }

    static String readText(String message) {
        while (true) {
            System.out.print(ConsoleUI.color(ConsoleUI.YELLOW, message));
            String text = sc.nextLine().trim();
            if (!text.isEmpty()) {
                return text;
            }
            ConsoleUI.error("This field cannot be empty.");
        }
    }
}