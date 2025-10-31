package hw.homework.task1;

public class Calculator {
    public static <T extends Number> double sum(T a, T b){
        return a.doubleValue()+b.doubleValue();
    }

    public static <T extends Number> double multiply(T a, T b){
        return a.doubleValue() * b.doubleValue();
    }

    public static <T extends Number> double divide(T a, T b){
        if (b.doubleValue() == 0){
            throw new ArithmeticException("Деление на ноль не допускается!");
        }
        return a.doubleValue() / b.doubleValue();
    }

    public static <T extends Number> double subtract(T a, T b){
        return a.doubleValue() - b.doubleValue();
    }
}
