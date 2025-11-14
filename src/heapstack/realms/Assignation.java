package heapstack.realms;

public class Assignation {

    void primitives(){

        int n;      // allocate space in memory to save an int (00000000000000000000)
        n = 5;      // mutate the space to represent a 5 (00000000000000000101)
        int m = 6;  // same above operation but in single line
    }

    void references(){
        Object a;                           // allocate space in memory to save an Object reference (x0000)
        a = new Object();                   // create a new Object and save it somewhere else, reference variable remembers Object address (x3480)
        Object b = new String("");  // same above operation but in single line
    }
}
