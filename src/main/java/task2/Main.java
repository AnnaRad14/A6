package task2;

import java.lang.reflect.Method;

public class Main {
    public static void main(String[] args) throws Exception {

        Calculator calc = new Calculator();

        Method method = calc.getClass().getMethod("add", int.class, int.class);

        if (method.isAnnotationPresent(Calc.class)) {
            Calc annotation = method.getAnnotation(Calc.class);

            int a = annotation.num1();
            int b = annotation.num2();

            method.invoke(calc, a, b);
        }
    }
}