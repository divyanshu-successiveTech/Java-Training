public class loops {
    public static void main(String[] args) {
        //for loop
        System.out.println("for loop");
        for(int i=0;i<5;i++){
            System.out.println(i);
        }

        System.out.println("\n");
        //while loop
        System.out.println("while loop");
        int i=0;
        while(i<5){
            System.out.println(i);
            i++;
        }

        System.out.println("\n");
        System.out.println("do-while loop");
        int j =1;
        do{
            System.out.println(j);
            j++;

        }while(j<5 && j>1);


        System.out.println("\n");
        System.out.println("using break statement");


        
        for(int k=0;k<5;k++){
            if(k==3){
                break;
            }
            System.out.println(k);
        }

        System.out.println("\n");
        System.out.println("using continue keyword");

        for(int x=0;x<5;x++){
            if(x==3){
                continue;
            }
            System.out.println(x);
        }
    }



}
