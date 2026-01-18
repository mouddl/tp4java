class Calculator {
    public double divide(double a, double b) {
        if (b == 0) {
            System.out.println("Error: Division by zero not possible.");
            return 0;
        }
        return a / b;
    }

    public int convertToNumber(String text) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            System.out.println("Error: '" + text + "' is not a valid number");
            return 0;
        }
    }

    public double calculate(char operation, double a, double b) {
        switch (operation) {
            case '+': return a + b;
            case '-': return a - b;
            case '*': return a * b;
            case '/': return divide(a, b);
            default:
                System.out.println("Error: Operation '" + operation + "' not supported");
                return 0;
        }
    }
}

class TooFastException extends Exception {
    public TooFastException(int speed) {
        super("This is an exception of type TooFastException. Speed involved: " + speed);
    }
}

class Vehicle {
    public Vehicle() {}

    public void testSpeed(int speed) throws TooFastException {
        if (speed > 90) {
            throw new TooFastException(speed);
        }
        System.out.println("Speed " + speed + " is acceptable.");
    }
}

public class ex3 {
    public static void main(String[] args) {
        System.out.println("=== Testing Calculator ===");
        Calculator calc = new Calculator();

        System.out.println("Divide 10 by 2: " + calc.divide(10, 2));
        System.out.println("Divide 10 by 0: " + calc.divide(10, 0));

        System.out.println("Convert '123': " + calc.convertToNumber("123"));
        System.out.println("Convert 'abc': " + calc.convertToNumber("abc"));

        System.out.println("Calculate 5 + 3: " + calc.calculate('+', 5, 3));
        System.out.println("Calculate 10 / 2: " + calc.calculate('/', 10, 2));
        System.out.println("Calculate 5 & 3: " + calc.calculate('&', 5, 3));

        System.out.println("\n=== Testing Vehicle Speed ===");
        Vehicle vehicle = new Vehicle();

        try {
            vehicle.testSpeed(50);
        } catch (TooFastException e) {
            e.printStackTrace();
        }

        try {
            vehicle.testSpeed(120);
        } catch (TooFastException e) {
            e.printStackTrace();
        }
    }
}