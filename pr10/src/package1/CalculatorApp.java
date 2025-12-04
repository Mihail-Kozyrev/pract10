package package1;

import java.util.Scanner;

public class CalculatorApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BasicCalculator calculator = new BasicCalculator();

        System.out.print("Введите первое число: ");
        double firstNumber = scanner.nextDouble();

        System.out.print("Введите второе число: ");
        double secondNumber = scanner.nextDouble();

        System.out.println("Выберите операцию: ");
        System.out.println("1. Сложение");
        System.out.println("2. Вычитание");
        System.out.println("3. Умножение");
        System.out.println("4. Деление");
        int choice = scanner.nextInt();

        double result;
        switch (choice) {
            case 1:
                result = calculator.add(firstNumber, secondNumber);
                System.out.println("Результат: " + result);
                break;
            case 2:
                result = calculator.subtract(firstNumber, secondNumber);
                System.out.println("Результат: " + result);
                break;
            case 3:
                result = calculator.multiply(firstNumber, secondNumber);
                System.out.println("Результат: " + result);
                break;
            case 4:
                try {
                    result = calculator.divide(firstNumber, secondNumber);
                    System.out.println("Результат: " + result);
                } catch (ArithmeticException e) {
                    System.out.println(e.getMessage());
                }
                break;
            default:
                System.out.println("Неверный выбор операции.");
        }

        scanner.close();
    }
}
