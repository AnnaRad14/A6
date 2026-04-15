package task4;

public class MyClass {

    @Math(num1 = 100, num2 = 200)
    public void mathSum(int num1, int num2) {
        System.out.println("Сума = " + (num1 + num2));
    }
}