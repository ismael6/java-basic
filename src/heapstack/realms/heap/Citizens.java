package heapstack.realms.heap;

import java.util.Collections;

// Any attribute
// Any Object
public class Citizens {



    int a;      // Attributes (and its values) (any type)
    Object o;   // Attributes (and its values) (any type)





    static void m1(){
        new Object(); // Any object defined anywhere
    }

    static {
        System.out.println(new int[]{3,4,5}); // Any object defined anywhere
    }

    {
        var t = "Hi"; // Any object defined anywhere
    }

    static void m2(){
        new Object(); // Any object defined anywhere
        Integer number = 3; // Any object defined anywhere
        class nested{
            static void m2(){
                Collections.emptyList(); // Any object defined anywhere
            }
        }
    }
}