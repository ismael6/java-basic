package heapstack.realms.stack;

import java.time.LocalDateTime;
import java.time.Period;

// Method executions
// Variable definitions
// primitives (not in Attributes)
public class Citizens {


    void caller(){
        m1();                           // method runtime execution
        LocalDateTime.now()             // method runtime execution
            .minus(Period               // method runtime execution
                    .ofDays(5));        // method runtime execution
    }



    void m1(){
        int a;              // local variable
        a = 5;              // local primitive value
        Object o;           // local variable
        o = new Object();   // Object is created in heap memory!!!!
    }
}
