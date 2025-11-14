package heapstack.inaction.references;

public class Mutation {

    int n;

    static void main() {
        toMutateOrNotMutate();
    }

    static void toMutateOrNotMutate(){
        Mutation o1 = new Mutation();
        o1.n = 1;
        System.out.println(o1.n);
        change(o1);
        System.out.println(o1.n);
    }

    static void change(Mutation m){
        m.n = 999;
    }
}
