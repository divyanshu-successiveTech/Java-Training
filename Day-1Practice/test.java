import java.util.*;

class test{
    public static void main(String[] args){

        printing();
        printingAgain();
        IO();

    }

    public static void printing(){
            System.out.println("First Line");
        }


    public static void printingAgain(){
        System.out.print("Second Line");
    }


    public static void IO(){

        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a number");
        int input = sc.nextInt();
        System.out.println(input);
        sc.close();
    }

    
}


//OR

// class test{
//     public static void main(String[] args){


            // test t1= new test();
//         t1.printing();
//         t1.printingAgain();

//     }

//     public void printing(){
//             System.out.println("First Line");
//         }


//     public void printingAgain(){
//         System.out.print("Second Line");
//     }

    
// }