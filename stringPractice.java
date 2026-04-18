public class StringPractice {
    public static void main(String[] args) {
        
        // Declare and initialize String variables
        String str1 = "Hello";
        String str2 = "World";

        // 1. length()
        System.out.println("Length of str1: " + str1.length());

        // 2. concat() (or + operator)
        String combined = str1.concat(" ").concat(str2);
        System.out.println("Concatenated String: " + combined);

        // 3. toUpperCase() and toLowerCase()
        System.out.println("Uppercase: " + combined.toUpperCase());
        System.out.println("Lowercase: " + combined.toLowerCase());

        // 4. substring()
        System.out.println("Substring (0 to 5): " + combined.substring(0, 5));

        // 5. equals() and equalsIgnoreCase()
        String str3 = "hello";
        System.out.println("str1 equals str3: " + str1.equals(str3));
        System.out.println("str1 equalsIgnoreCase str3: " + str1.equalsIgnoreCase(str3));

        // 6. replace()
        System.out.println("Replace 'l' with 'x': " + str1.replace('l', 'x'));

        // 7. charAt()
        System.out.println("Character at index 1 in str1: " + str1.charAt(1));
    }
}
