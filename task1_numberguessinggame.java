import java.util.Scanner;
public class task1_numberguessinggame{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number: ");
        int guess=sc.nextInt();

        int random_number=0;
        if (guess<random_number){
            System.out.println("too low");
        }
        else if(guess==random_number){
            System.out.println("equall");
        }
        else{
            System.out.println("too high");
        }

    }
}