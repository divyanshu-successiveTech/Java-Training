public class operators {
    public static void main(String[] args) {
        int a = 10, b = 3;
        System.out.println("\n");
        System.out.println("Arithmetic Operators:");

        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b));
        System.out.println("a % b = " + (a % b));


        System.out.println("\n");
        System.out.println("Relational Operators:");

        System.out.println("a == b: " + (a == b));
        System.out.println("a != b: " + (a != b));
        System.out.println("a > b: " + (a > b));
        System.out.println("a < b: " + (a < b));
        System.out.println("a >= b: " + (a >= b));
        System.out.println("a <= b: " + (a <= b));


        boolean x = true, y = false;
        System.out.println("\n");

        System.out.println("Logical Operators:");

        System.out.println("x && y: " + (x && y));
        System.out.println("x || y: " + (x || y));
        System.out.println("!x: " + (!x));


        int c = 5;
        System.out.println("\n");
        System.out.println("Assignment Operators:");

        System.out.println("c =" + c);
        c += 3;
        System.out.println("c += 3:" + c);
        c -= 2;
        System.out.println("c -= 2:" + c);
        c *= 2;
        System.out.println("c *= 2:" + c);
        c /= 3;
        System.out.println("c /= 3:" + c);
        c %= 2;
        System.out.println("c %= 2:" + c);
        
        int d = 7;

        System.out.println("\n");

        System.out.println("Unary Operators:");

        System.out.println("d = " + d);
        System.out.println("++d: " + (++d));
        System.out.println("d++: " + (d++));
        System.out.println("d after d++: " + d);
        System.out.println("--d: " + (--d));
        System.out.println("d--: " + (d--));
        System.out.println("d after d--: " + d);


        System.out.println("\n");
        System.out.println("Not operator");
        boolean bool = false;
        System.out.println("!bool: " + (!bool));

        System.out.println("\n");

        System.out.println("Ternary Operator:");


        String str = (a>b)?"A is bigger":"B is bigger";
        System.out.println(str);

        
    }
    
}
