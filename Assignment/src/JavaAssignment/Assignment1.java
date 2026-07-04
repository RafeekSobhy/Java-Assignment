package JavaAssignment;

import java.util.Scanner;

public class Assignment1 {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int option;

        do {
            System.out.println("=========================");
            System.out.println("Number Analyzer Menu");
            System.out.println("=========================");
            System.out.println("1 - Print Numbers 10 to 1");
            System.out.println("2 - Print Even/Odd Report");
            System.out.println("3 - Check Number Type");
            System.out.println("4 - Calculate Sum Between Two Numbers");
            System.out.println("5 - Exit");
            System.out.println("=========================");
            System.out.print("Enter your choice: ");

            option = input.nextInt();

            switch (option) {
                case 1:
                    numberDescending();
                    break;
                case 2:
                    numberevenorodd();
                    break;
                case 3:
                    System.out.println("Enter a number: ");
                    int n=input.nextInt();
                    System.out.println(checkNumbersType(n));
                    break;
                case 4:
                    System.out.println("Enter 1st number: ");
                    int n1=input.nextInt();
                    System.out.println("Enter 2nd number: ");
                    int n2=input.nextInt();
                    System.out.println("The sum is: " +sumTwoNumbers(n1,n2));
                    break;
                case 5:
                    System.out.println("Thank you for using number analyzer menu!");
                    break;
                default:
                    System.out.println("Invalid choice");
            }

        }while (option != 5) ;
        input.close();
    }
    /**this method is used to print numbers in descending order from 10 to 1* */
    //Method 1
    public static void numberDescending(){
        for(int i=10;i>=1;i--){
            System.out.println(i);
        }
    }
    /**This method is used to print numbers from 1 to 10 and say if they are even or odd*/
    //Method 2
    public static void numberevenorodd(){
        for(int i=1;i<=10;i++){
            if(i%2==0){
                System.out.println(i + " is even");
            }else {
                System.out.println(i + " is odd");
            }
        }
    }
    /** This method I enter a number, and it checks if the number entered is positive or negative or equals zero and then return the result in the form of string
     * @param n the number taken from the user to be checked
     * @return it returns "Number is positive",or "Number is negative", or "Number is zero"
     */
    //Method3
    public static String checkNumbersType(int n){
        if(n>0){
            return "Number is positive";
        } else if (n<0) {
            return "Number is negative";
        }else  {
            return "Number is zero";
        }
    }

    //or
    /* public static void checkNumbersType(){
        System.out.println("Please enter a number: ");
        int n =  input.nextInt();
        if(n>0){
            System.out.println("Number is positive");
        } else if (n<0) {
            System.out.println("Number is negative");
        }
        else  {
            System.out.println("Number is zero");
        }
    }*/
    /** This method is used to add two numbers (n1,n2) and returns their sum
     * @param n1 is the first number to be added
     * @param n2 is the second number to be added
     * @return is used to return the sum from n1 and n2
     */
    //Method4
    public static int sumTwoNumbers(int n1, int n2){
        return n1+n2;
    }


    //or
    /*public static void sumTwoNumbers(){
        System.out.println("Please enter 1st number: ");
        int n1 = input.nextInt();
        System.out.println("Please enter 2nd number: ");
        int n2 = input.nextInt();
        int sum = n1+n2;
        System.out.println("The sum is: " + sum);
    }*/
}
