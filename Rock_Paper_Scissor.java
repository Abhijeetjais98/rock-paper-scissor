import java.util.Random;
import java.util.Scanner;

public class Rock_Paper_Scissor {
    public static void main(String[] args) {

        System.out.println("Rock Paper Scissor game\n");
        // 0 for rock
        // 1 for paper
        // 2 for scissor


        Scanner sc=new Scanner(System.in);
        System.out.println("Enter 0 for Rock | 1 for Paper | 2 for Scissor");
        int user_Num=sc.nextInt();

        Random random=new Random();
        int comp_in=random.nextInt(3);
        
        if(user_Num==comp_in){
            System.out.println("Draw");
        }
        else if(user_Num==0 && comp_in==2 || user_Num==1 && comp_in==0 || user_Num==2 && comp_in==1){
            System.out.println("You WIN!!!");
        }
        else{
            System.out.println("Computer WIN");
        }

        System.out.print("Computer Choice : ");
        if(comp_in==0){
            System.out.println("Rock");
        }
        else if(comp_in==1){
            System.out.println("Paper");
        }
        else {
            System.out.println("Scissor");
        }

        sc.close();
    }
}
