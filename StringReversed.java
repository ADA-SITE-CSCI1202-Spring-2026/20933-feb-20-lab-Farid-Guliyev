public class StringReversed {

    public static void main(String[] args) {
        String text = "Hello";
        String reversed = reverseString(text);
        System.out.println(reversed);
    }

    public static String reverseString(String input) {
        StringBuilder reversed = new StringBuilder();

        for (int i = input.length() - 1; i >= 0; i--) {
            reversed.append(input.charAt(i));
        }

        return reversed.toString();
    }
}