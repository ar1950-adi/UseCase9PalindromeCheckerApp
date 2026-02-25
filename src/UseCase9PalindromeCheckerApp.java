public class UseCase9PalindromeCheckerApp {

    public static void main(String[] args) {

        String original = "madam";

        if (isPalindrome(original, 0, original.length() - 1)) {
            System.out.println(original + " is a Palindrome");
        } else {
            System.out.println(original + " is NOT a Palindrome");
        }
    }

    // Recursive method
    public static boolean isPalindrome(String str, int start, int end) {
        // Base condition
        if (start >= end) {
            return true;
        }
        // Compare characters
        if (str.charAt(start) != str.charAt(end)) {
            return false;
        }
        // Recursive call
        return isPalindrome(str, start + 1, end - 1);
    }
}