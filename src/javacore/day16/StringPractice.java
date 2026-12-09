
public class StringPractice {
    public static void main(String[] args) {

        String s = "Java Programming";

        // 1. Length
        System.out.println("Length: " + s.length());

        // 2. Character at an index
        System.out.println("Character at index 2: " + s.charAt(2));

        // 3. Convert to uppercase
        System.out.println("Uppercase: " + s.toUpperCase());

        // 4. Convert to lowercase
        System.out.println("Lowercase: " + s.toLowerCase());

        // 5. Compare strings
        String a = "Java";
        String b = "JAVA";

        System.out.println("equals(): " + a.equals(b));
        System.out.println("equalsIgnoreCase(): " +
                a.equalsIgnoreCase(b));

        // 6. Check whether a substring exists
        System.out.println("Contains Program: " +
                s.contains("Program"));

        // 7. Find first occurrence
        System.out.println("First occurrence of 'a': " +
                s.indexOf('a'));

        // 8. Find last occurrence
        System.out.println("Last occurrence of 'a': " +
                s.lastIndexOf('a'));

        // 9. Extract substring
        System.out.println("Substring: " + s.substring(0, 4));

        // 10. Remove leading and trailing spaces
        String name = "  Abhishek  ";
        System.out.println("Trimmed: " + name.trim());

        // 11. Replace characters
        System.out.println("Replace: " + a.replace('a', 'o'));

        // 12. Check whether string is empty
        String empty = "";
        System.out.println("Is empty: " + empty.isEmpty());

        // 13. Traverse a string
        System.out.println("Characters:");

        for (int i = 0; i < s.length(); i++) {
            System.out.println(s.charAt(i));
        }
    }
}
