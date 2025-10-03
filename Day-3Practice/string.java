
public class string {
    public static void main(String[] args) {
        String str1 = "ABCD";
        String str2 = "ABCD";
        String str3 = "AAAAA";

        System.out.println("Length of first string is: " + str1.length());

        System.out.print("Characters in the first string are: ");
        for (int i = 0; i < str1.length(); i++) {
            System.out.print(str1.charAt(i) + " ");
        }
        System.out.println();

        String sub = str1.substring(1, 4);
        System.out.println("Substring of the string is " + sub);

        System.out.println("str1 equals str2" + str1.equals(str2));
        System.out.println("str1 equals str3 " + str1.equals(str3));

        System.out.println("str1 compareTo str2: " + str1.compareTo(str2));
        System.out.println("str1 compareTo str3: " + str1.compareTo(str3));
    }
    
}
