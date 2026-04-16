package exceptionhandling;

class Calculator {
    int divide(int a, int b) throws InvalidNumberException {
        if (b == 0) {
            throw new InvalidNumberException("Cannot divide by zero");
        }
        return a / b;
    }
}
