package ua.lpnu.hello;

/** Мінімальна бібліотечна функція, яку перевіряє юніт-тест. */
public final class MathLib {
    private MathLib() {
    }

    /** Повертає суму двох цілих чисел. */
    public static int add(int a, int b) {
        return a + b;
    }
}
