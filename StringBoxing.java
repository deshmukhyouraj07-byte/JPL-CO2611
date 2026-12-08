import java.util.Scanner;

public class StringBoxing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = sc.nextLine();

        System.out.println("Length: " + s.length());
        System.out.println("Uppercase: " + s.toUpperCase());
        System.out.println("Lowercase: " + s.toLowerCase());
        System.out.println("First character: " + s.charAt(0));
        System.out.println("Trimmed: " + s.trim());

        String rev = "";
        for (int i = s.length() - 1; i >= 0; i--) {
            rev = rev + s.charAt(i);
        }
        System.out.println("Reverse: " + rev);

        if (s.equalsIgnoreCase(rev)) {
            System.out.println("It is a palindrome");
        } else {
            System.out.println("It is not a palindrome");
        }

        int vowels = 0;
        String low = s.toLowerCase();
        for (int i = 0; i < low.length(); i++) {
            char ch = low.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                vowels++;
            }
        }
        System.out.println("Vowels: " + vowels);

        System.out.print("Enter a word to search: ");
        String word = sc.nextLine();
        System.out.println("Contains word: " + s.contains(word));
        System.out.println("Index of word: " + s.indexOf(word));

        System.out.print("Enter a word to replace it with: ");
        String newWord = sc.nextLine();
        System.out.println("After replace: " + s.replace(word, newWord));

        System.out.print("Enter another string to join: ");
        String other = sc.nextLine();
        System.out.println("Joined: " + s.concat(" " + other));
        System.out.println("Both strings equal: " + s.equals(other));

        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        Integer boxed = num;
        int unboxed = boxed;
        System.out.println("Boxing: int " + num + " to Integer " + boxed);
        System.out.println("Unboxing: Integer " + boxed + " to int " + unboxed);

        String numText = "100";
        int parsed = Integer.parseInt(numText);
        Integer valueObj = Integer.valueOf(parsed + num);
        System.out.println("String 100 to int plus your number: " + valueObj);
        System.out.println("Integer to String: " + valueObj.toString());
    }
}
