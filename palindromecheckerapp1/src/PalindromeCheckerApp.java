public class PalindromeCheckerApp {

    static final String APP_NAME = "Palindrome Checker App";
    static final String VERSION = "Version 1.0";

    public static void main(String[] args) {

        displayWelcomeMessage();

        System.out.println("Application is ready...\n");
    }

    public static void displayWelcomeMessage() {
        System.out.println("====================================");
        System.out.println("Welcome to " + APP_NAME);
        System.out.println(VERSION);
        System.out.println("====================================");
    }
}