package task4;

import java.lang.reflect.Method;

public class Main {
    public static void main(String[] args) throws Exception {

        MyClass obj = new MyClass();

        Method method = obj.getClass().getMethod("mathSum", int.class, int.class);

        if (method.isAnnotationPresent(Math.class)) {
            Math math = method.getAnnotation(Math.class);

            method.invoke(obj, math.num1(), math.num2());
        }
    }
}