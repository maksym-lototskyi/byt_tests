package calculator;

public class Calculator {
    public double calculate(double a, double b, String operation){
        return switch (operation){
            case "+" -> add(a, b);
            case "-" -> subtract(a, b);
            case "*" -> multiply(a, b);
            case "/" -> divide(a, b);
            default -> throw new IllegalArgumentException("Invalid operation");
        };
    }

    private double add(double a, double b){
        double result = a + b;
        handleOverflow(result);
        return result;
    }
    private double subtract(double a, double b){
        double result = a - b;
        handleOverflow(result);
        return result;
    }
    private  double multiply(double a, double b){
        double result = a * b;
        handleOverflow(result);
        return result;
    }
    private double divide(double a, double b){
        if(b == 0){
            throw new ArithmeticException("Can not divide by zero");
        }
        double result = a / b;
        handleOverflow(result);
        return result;
    }

    private void handleOverflow(double r){
        if(Double.isInfinite(r)){
            throw new ArithmeticException("Double overflow occurred");
        }
    }
}
