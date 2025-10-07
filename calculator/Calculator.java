// A simple Four arithmetic operation calculator
public class Calculator {
    // Method for adding
    public static double Add(double num1, double num2) {
        return num1 + num2;
    }
    // Method for subtracting
    public static double subtract(double num1, double num2) {
        return num1 - num2;
    }
    // Method for multiplying
    public static double multiply(double num1, double num2) {
        return num1 * num2;
    }
    // Method for dividing
    public static double divide(double num1, double num2) {
        if (num2 == 0){
            throw  new  ArithmeticException("Canot divide by zero");
        }
        return num1 / num2;
    }


    public static void main(String[] args) {
        double num1 = 9;
        double num2 = 3;
        double result;

        // adding the number
        result = Add(num1, num2);
        System.out.println("The sum of "+ num1 + " and "+ num2 + " is "+ result);

        // Dividing the number
        result = divide(num1, num2);
        System.out.println("The quotient of "+ num1 + " and "+ num2 + " is "+ result);
    }
    
}