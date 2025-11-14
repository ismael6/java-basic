package heapstack.realms.stack;

public class Intro {

    static void main() {
        m2();
    }

    //every call to m1() creates a block in stack memory
    static void recursive(){
        System.out.println("m1");
        recursive();
    }


    //for each completed method, its corresponding block is released from stack
    static void m2(){
        while(true){
            methodFinishes();
        }
    }

    static void methodFinishes(){

    }
}
