import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введи число: ");
        String line = scanner.nextLine();
        String[] massive = line.split(" ");
        if (massive.length != 3) {
            throw new Exception("Ошибка, неверный формат ввода");
        }

        int numberOne = Integer.parseInt(massive[0]);
        int numberTwo = Integer.parseInt(massive[2]);
        String operator = massive[1];

        if (numberOne < 1 || numberTwo < 1 || numberOne > 10 || numberTwo > 10) {
            throw new Exception("Ошибка, числа должны быть в диапазоне от 1 до 10 включительно");
        }

        int result = switch (operator) {
            case "+" -> numberOne + numberTwo;
            case "-" -> numberOne - numberTwo;
            case "/" -> numberOne / numberTwo;
            case "*" -> numberOne * numberTwo;
            default -> throw new Exception("Ошибка, неправильный оператор: " + operator);
        };
        System.out.println("Ответ: " + result);
    }
}