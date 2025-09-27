import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter words separated by spaces:");
        String input = sc.nextLine();

        WordCount wc = new WordCount(input); // make object
        wc.displayCounts(); // print answer
    }
}