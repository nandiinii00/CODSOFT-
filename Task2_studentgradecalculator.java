import java.util.Scanner;
public class Task2_studentgradecalculator{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter marks of Maths = ");
        int maths=sc.nextInt();
        System.out.println("Enter marks of Maths = ");
        int physics=sc.nextInt();
        System.out.println("Enter marks of Maths = ");
        int chemistry=sc.nextInt();
        System.out.println("Enter marks of Maths = ");
        int English=sc.nextInt();
        System.out.println("Enter marks of Maths = ");
        int computerScience=sc.nextInt();

        int sum = maths+physics+chemistry+English+computerScience;
        int percentage=sum/5;

        System.out.println("Total marks are: "+sum);
        System.out.println("Average percentage is: "+percentage);

        if (percentage<=100 || percentage>=90){
            System.out.println("Grade A");

        }
        else if (percentage<90 || percentage>=80){
            System.out.println("Grade B");

        }
        else if (percentage<80 || percentage>=60){
            System.out.println("Grade C");
        }
        else if(percentage<60 || percentage>=45){
            System.out.println("Grade D");
        }
        else if (percentage<45 || percentage>=33){
            System.out.println("Grade E");
        }
        else{
            System.out.println("You are fail.");
        }
    }
}