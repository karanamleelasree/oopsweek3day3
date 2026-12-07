
class Calculator {

    // Add two integers
    int add(int a, int b) {
        return a + b;
    }

    // Add three integers
    int add(int a, int b, int c) {
        return a + b + c;
    }

    // Add two doubles
    double add(double a, double b) {
        return a + b;
    }

    // Add different data types
    double add(int a, double b) {
        return a + b;
    }

    // Multiply two integers
    int multiply(int a, int b) {
        return a * b;
    }

    // Multiply three integers
    int multiply(int a, int b, int c) {
        return a * b * c;
    }

    // Multiply two doubles
    double multiply(double a, double b) {
        return a * b;
    }
}

public class Main4{
    public static void main(String[] args) {

        Calculator c = new Calculator();

        System.out.println("Add two integers: " + c.add(10, 20));

        System.out.println("Add three integers: " +
                           c.add(10, 20, 30));

        System.out.println("Add two doubles: " +
                           c.add(10.5, 20.5));

        System.out.println("Add different data types: " +
                           c.add(10, 20.5));

        System.out.println("Multiply two integers: " +
                           c.multiply(5, 4));

        System.out.println("Multiply three integers: " +
                           c.multiply(2, 3, 4));

        System.out.println("Multiply two doubles: " +
                           c.multiply(2.5, 4.0));
    }
}
