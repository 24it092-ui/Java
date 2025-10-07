package Java_self_study;

public class OperatorsDemo {
    public static void main(String[] args) {
        int a = 10, b = 5;

        int add = a + b;
        int sub = a - b;
        int mul = a * b;
        int div = a / b;
        int mod = a % b;

        boolean isEqual = a == b;
        boolean isGreater = a > b;

        a += 5;
        b *= 2;

        System.out.println("Addition: " + add);
        System.out.println("Subtraction: " + sub);
        System.out.println("Multiplication: " + mul);
        System.out.println("Division: " + div);
        System.out.println("Modulus: " + mod);
        System.out.println("Equality: " + isEqual);
        System.out.println("Greater: " + isGreater);
        System.out.println("a after += 5: " + a);
        System.out.println("b after *= 2: " + b);
    }
}

