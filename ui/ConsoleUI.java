package ui;

public class ConsoleUI {

    // Set to false if your terminal shows strange characters like ←[32m
    private static final boolean USE_COLORS = true;

    // ANSI color codes (constants, so static final)
    private static final String RESET = "\u001B[0m";
    public static final String RED    = "\u001B[31m";
    public static final String GREEN  = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String CYAN   = "\u001B[36m";
    public static final String BOLD   = "\u001B[1m";

    // Wraps text in a color code, then resets the color
    public static String color(String code, String text) {
        if (!USE_COLORS) {
            return text;
        }
        return code + text + RESET;
    }

    public static void banner() {
        System.out.println(color(CYAN, "+==========================================+"));
        System.out.println(color(CYAN, "|") + color(BOLD + YELLOW,
                "       MYSTERY INVESTIGATION SYSTEM       ") + color(CYAN, "|"));
        System.out.println(color(CYAN, "|") + color(CYAN,
                "        Solve the case, Detective!        ") + color(CYAN, "|"));
        System.out.println(color(CYAN, "+==========================================+"));
    }

    public static void heading(String text) {
        System.out.println();
        System.out.println(color(BOLD + CYAN, "=== " + text + " ==="));
    }

    public static void line() {
        System.out.println(color(CYAN, "-----------------------------------------------"));
    }

    public static void menuItem(int number, String text) {
        System.out.println("  " + color(YELLOW, "[" + number + "]") + " " + text);
    }

    public static void success(String message) {
        System.out.println(color(GREEN, "[+] " + message));
    }

    public static void error(String message) {
        System.out.println(color(RED, "[X] " + message));
    }

    public static void info(String message) {
        System.out.println(color(YELLOW, "[!] " + message));
    }
}