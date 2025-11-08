package calculator;

public class Main {
    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.calculate(5, 6, "+");
        calculator.calculate(2, 3, "*");
        calculator.calculate(4, 2, "/");
        calculator.calculate(2, 3, "-");
    }
}
