import java.util.Scanner;

public class DiceJack{
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int rolldice1 = rollDice();
        int rolldice2 = rollDice();
        int rolldice3 = rollDice();

        System.out.print("Enter the number you want to roll (betwen 1 - 6): ");
        int num1 = scan.nextInt();
        int num2 = scan.nextInt();
        int num3 = scan.nextInt();

        if (isLessThanOne(num1, num2, num3) || (areGreaterThanSix(num1, num2, num3))){
            System.out.println("Invalid input. Please enter numbers between 1 and 6.");
            System.exit(0);
        }

        int sumOfNumbers = num1 + num2 + num3;
        int sumOfRolledDice = rolldice1 + rolldice2 + rolldice3;

        if (userWon(sumOfNumbers ,sumOfRolledDice)){
            System.out.println("You won!");
        } else {
            System.out.println("You lost!");
        }

        System.out.println("Your sum: " + sumOfNumbers + " Dice Sum: " + sumOfRolledDice);

        scan.close();  

    }

    public static boolean isLessThanOne(int num1, int num2, int num3){
        return num1 < 1 || num2 < 1 || num3 < 1;
    }

    public static boolean areGreaterThanSix(int num1, int num2, int num3){
        return num1 > 6 || num2 > 6 || num3 > 6;
    }

    public static boolean userWon(int sumNumbers , int rolldice){
        return (sumNumbers > rolldice && (sumNumbers - rolldice) <3);
    }

    public static int rollDice(){
        double roll = Math.random()* 6 +1;
        return (int)roll;
    }
}