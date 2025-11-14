package heapstack.inaction.primitives;

public class PassByValue {

    static void main() {
        int m1 = 1;
        int m2 = 2;
        System.out.println("m1: " + m1);
        System.out.println("m2: " + m2);

        System.out.println();

        m2 = m1;
        System.out.println("m1: " + m1);
        System.out.println("m2: " + m2);

        System.out.println();

        m2 = 99;
        System.out.println("m1: " + m1);
        System.out.println("m2: " + m2);
    }
}
