import java.util.Scanner;

public class GKQuiz {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int score = 0;

        System.out.println("===== High School General Knowledge Quiz =====");

        System.out.println("1) What is the capital of Bangladesh?");
        System.out.println("1) Chittagong");
        System.out.println("2) Dhaka");
        System.out.println("3) Rajshahi");
        System.out.println("4) Sylhet");
        System.out.print("Your answer: ");
        if (sc.nextInt() == 2) score++;

        System.out.println("\n2) Which planet is known as the Red Planet?");
        System.out.println("1) Venus");
        System.out.println("2) Earth");
        System.out.println("3) Mars");
        System.out.println("4) Jupiter");
        System.out.print("Your answer: ");
        if (sc.nextInt() == 3) score++;

        System.out.println("\n3) Who wrote 'Gitanjali'?");
        System.out.println("1) Nazrul Islam");
        System.out.println("2) Rabindranath Tagore");
        System.out.println("3) Jibanananda Das");
        System.out.println("4) Bankim Chandra");
        System.out.print("Your answer: ");
        if (sc.nextInt() == 2) score++;

        System.out.println("\n4) What is the chemical symbol of Water?");
        System.out.println("1) CO2");
        System.out.println("2) H2O");
        System.out.println("3) O2");
        System.out.println("4) NaCl");
        System.out.print("Your answer: ");
        if (sc.nextInt() == 2) score++;

        System.out.println("\n5) Which is the largest continent?");
        System.out.println("1) Africa");
        System.out.println("2) Asia");
        System.out.println("3) Europe");
        System.out.println("4) Antarctica");
        System.out.print("Your answer: ");
        if (sc.nextInt() == 2) score++;

        System.out.println("\n===== QUIZ FINISHED =====");
        System.out.println("Your Score: " + score + " out of 5");
    }
}
