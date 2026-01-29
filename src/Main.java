import java.util.Scanner;

// homework turn into loop


public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Grading Program");
        System.out.println("provides letter grade given number grade");

        while(true){

            System.out.println("please input number grade to exit enter -1");
            double numberGrade = scanner.nextDouble();
            if(numberGrade == -1){
                System.out.println("exiting program!33");
                break;
            }else{
                System.out.println("grade is " + numberGrade);
                numberToLetter(numberGrade);
            }
        }
    }

    public static void numberToLetter(double numberGrade){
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

