package heapstack.inaction.references;

public class PassByValue {

    static void main() {
        Object o1 = new Object();
        Object o2 = new Object();
        System.out.println(o1);
        System.out.println(o2);

        System.out.println();

        o1 = o2;
        System.out.println(o1);
        System.out.println(o2);

        System.out.println();

        o2 = new Object();
        System.out.println(o1);
        System.out.println(o2);
    }
}
