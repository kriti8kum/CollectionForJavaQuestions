package firstPackage;

import java.util.Vector;

public class Vectors {

    // Vector provides a dynamic array in java , similar to ArrayLsut, but with
    // Sychronized methods for thread safety. While slower deu to
    // synchronization methods for thread safety
    // synchronization overhead, it is usefful in multi-thread environemtns
    // Like ArrayList , it resizes automatically during element mainuplation

    public static void main(String[] args) {
        Vector<Integer> v = new Vector<>();

        for(int i=1; i<=5; i++){
            v.add(i);
        }

        // Printing all elements
        System.out.println(v);

        v.remove(1);
        System.out.println(v);
        for(int i = 0 ; i<=v.size();i++){
            System.out.println(v.get(i)+" ");
        }
    }
}
