package heapstack.inaction.primitives;

public class Mutation {

    static void main() {
        toMutateOrNotMutate();
    }

    static void toMutateOrNotMutate(){
        int n = 1;
        System.out.println(n);
        change(n);
        System.out.println(n);
    }

    static void change(int n){
        n = 999;
    }
}
