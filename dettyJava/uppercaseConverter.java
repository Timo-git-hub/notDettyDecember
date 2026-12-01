import java.util.Scanner;

public class uppercaseConverter {
    public static String convertToUppercase(String input) {
        return input.toUpperCase();
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String sentence = input.nextLine();

        String result = convertToUppercase(sentence);

        System.out.println("output => " + result);
    }
}
