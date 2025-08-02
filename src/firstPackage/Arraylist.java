package firstPackage;

import java.util.ArrayList;


///  ArrayList provides a dynamic array in java that resizes automaticcally
/// as elements are added or removed.
/// Although slower than standard arrays, it is efficient for frequent modifctions.
/// It supports random access but cannot store primitive types directly - wrapper class
/// like Integer or Character are required.
public class Arraylist {

    public static void main(String[] args) {
        ArrayList<Integer> al = new ArrayList<>();

        for(int i =0; i<5; i++){
            al.add(i);
        }
        System.out.println(al);

        al.remove(3);
        System.out.println(al);

        for(int i=0; i<al.size(); i++){
            System.out.println(al.get(i)+ " ");
        }

    }
}
