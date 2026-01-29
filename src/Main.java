import java.util.Scanner;

// homework turn into loop
// put the code in a seperate method


public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Grading Program");
        System.out.println("provides letter grade given number grade");

        System.out.println("please input number grade");
        double numberGrade = scanner.nextDouble();

        System.out.println("grade is " + numberGrade);

        if(numberGrade >= 90){
            System.out.println("you get an A");
        } else if (numberGrade >= 80) {
            System.out.println("you get a B");
        } else if (numberGrade >= 70) {
            System.out.println("you get an C");
        } else if (numberGrade >= 60) {
            System.out.println("you get an D");
        } else if (numberGrade < 60) {
            System.out.println("you get an F");
        }else{
            System.out.println("I can't give your letter grade");
        }
    }
}