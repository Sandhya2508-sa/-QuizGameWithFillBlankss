import java.util.Scanner;

public class QuizGameWithFillBlanks {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int score = 0;

        // Multiple Choice Questions
        System.out.println("===== QUIZ GAME =====");

        System.out.println("\n1. What is the capital of India?");
        System.out.println("A. Delhi");
        System.out.println("B. Mumbai");
        System.out.println("C. Chennai");
        System.out.println("D. Kolkata");
        System.out.print("Enter Answer: ");
        char ans1 = Character.toUpperCase(sc.next().charAt(0));

        if (ans1 == 'A') {
            score++;
        }

        System.out.println("\n2. Which language is used for Android development?");
        System.out.println("A. Python");
        System.out.println("B. Java");
        System.out.println("C. HTML");
        System.out.println("D. CSS");
        System.out.print("Enter Answer: ");
        char ans2 = Character.toUpperCase(sc.next().charAt(0));

        if (ans2 == 'B') {
            score++;
        }

        // Fill in the Blank Questions
        sc.nextLine(); // Clear buffer

        System.out.print("\n3. Fill in the blank: Java is a _____ language: ");
        String fill1 = sc.nextLine();

        if (fill1.equalsIgnoreCase("Programming")) {
            score++;
        }

        System.out.print("4. Fill in the blank: HTML stands for HyperText Markup _____ : ");
        String fill2 = sc.nextLine();

        if (fill2.equalsIgnoreCase("Language")) {
            score++;
        }

        System.out.println("\n===== RESULT =====");
        System.out.println("Your Score: " + score + "/4");
        System.out.println("Percentage: " + (score * 100 / 4) + "%");

        sc.close();
    }
}