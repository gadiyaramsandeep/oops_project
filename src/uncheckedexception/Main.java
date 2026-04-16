package uncheckedexception;

public class Main {
    public static void main(String[] args) {
        Calculator c = new Calculator();

        try {
            int result = c.divide(10, 0);
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero");
        }
    }
}