public class control {
    public static void main(String[] args) {

        System.out.println("If statement");
        System.out.println("\n");
        int num=5;
        if(num>=5){
            System.out.println("It is working");
        }




        System.out.println("\n");
        System.out.println("else if statements ");
        int num2= 10;
        if (num2<1) {
            System.out.println("The number is negative");
                       
        }else if (num2>0 && num2<5){
            System.out.println("Number less than 5");
        }else if(num2>10){
            System.out.println("Number is greater than 10");
        }else{
            System.out.println("The number is 10");
        }

        System.out.println("\n");
        System.out.println("Switch case");
        int a=  4;
        switch (a){
            case 1:
            System.out.println("The number is 1");
            break;
            case 2:
            System.out.println("the number is 2");
            break;
            case 3:
            System.out.println("the number is 3");;
            break;
            default:
            System.out.println("case not found");
        }

        System.out.println("\n");
        System.out.println("Nested if statements");
        int age = 25;
        if (age > 18) {
            if (age < 60) {
                System.out.println("Young");
            } else {
                System.out.println("Old");
            }
        } else {
            System.out.println("Kid");
        }

        System.out.println("\n");
        System.out.println("Nested switch statements");

        int outer=1;
        int inner=2;

        switch (outer){
            case 1:
            switch(inner){
                case 1:
                System.out.println("The inner item 1 is chosen");
                break;
                case 2:
                System.out.println("The inner item 2 is chosen");
                break;
                default:
                System.out.println("Out of bounds");

            }
            break;
            default:
            System.out.println("No option selected");
        }



        

    }
}
