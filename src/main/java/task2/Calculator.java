package task2;

public class Calculator {

    @Calc(num1 = 10, num2 = 20)
    public void add(int a, int b) {
        System.out.println("Сума: " + (a + b));
    }
}
