package ua.lpnu.hello;

/** Точка входу застосунку Hello World. */
public final class Main {
    private Main() {
    }

    public static void main(String[] args) {
        System.out.println("Hello, World!");
        System.out.println("2 + 3 = " + MathLib.add(2, 3));
    }
}
