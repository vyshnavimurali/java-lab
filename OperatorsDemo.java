public class OperatorsDemo {
    public static void main(String[] args) {
        int a = 10;

        // Increment / Decrement operators
        System.out.println("Original value of a: " + a);
        System.out.println("Post-increment (a++): " + (a++));
        System.out.println("After post-increment, a = " + a);
        System.out.println("Pre-increment (++a): " + (++a));
        System.out.println("After pre-increment, a = " + a);

        System.out.println("Post-decrement (a--): " + (a--));
        System.out.println("After post-decrement, a = " + a);
        System.out.println("Pre-decrement (--a): " + (--a));
        System.out.println("After pre-decrement, a = " + a);

        // Bitwise operators
        int x = 12; // 1100
        int y = 10; // 1010

        System.out.println("\nx = " + x + ", y = " + y);
        System.out.println("x & y (AND) = " + (x & y));
        System.out.println("x | y (OR) = " + (x | y));
        System.out.println("x ^ y (XOR) = " + (x ^ y));
        System.out.println("~x (NOT) = " + (~x));
        System.out.println("x << 2 (Left Shift) = " + (x << 2));
        System.out.println("x >> 2 (Right Shift) = " + (x >> 2));
    }
}
