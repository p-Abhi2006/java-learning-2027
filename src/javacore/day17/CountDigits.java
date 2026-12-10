package javacore.day17;
public class CountDigits {
    public static void main(String[] args) {
        String str = "Abhi2026Java21";
        int count = 0;

        for (int i = 0; i < str.length(); i++) {
            if (Character.isDigit(str.charAt(i))) {
                count++;
            }
        }
        System.out.println("Number of digits: " + count);
    }
}
