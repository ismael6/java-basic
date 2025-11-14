package heapstack.realms.heap;

import java.util.ArrayList;
import java.util.List;

// For faster experiment, set lower heap size: -Xms64m -Xmx64m
public class Intro {

    static void main() {
        heapOverload();
    }

    // every new Object is stored in heap memory
    static void heapOverload(){
        List<Object> l = new ArrayList<>();
        while(true){
            Object o = new Object();
            l.add(o);
            System.out.println(l.size());
        }
    }

    //Garbage collector release the unused objects from heap memory
    static void garbageCollectorWorks(){
        while(true){
            System.out.println(new Object());
        }
    }
}
