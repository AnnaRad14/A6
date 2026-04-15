package task3;

public class Main {
    public static void main(String[] args) {

        if (Dog.class.isAnnotationPresent(Anot.class)) {
            Anot a = Dog.class.getAnnotation(Anot.class);
            System.out.println("Annotation: " + a.value());
        }
    }
}