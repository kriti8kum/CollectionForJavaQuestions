package firstPackage;
import  java.util.*;
import java.io.*;
import java.util.LinkedList;

public class Linkedlistr {
    // It is a linear data structure where elements are stored non-contiguously
    // Each node contains data and a reference to the next node, forming a chain of elements linked by pointers

    public static void main(String[] args) {
        LinkedList<Integer> al = new LinkedList<>();

        //Appending new elemts at the end of the list
        for(int i =1; i<=5;i++){
            al.add(i);
        }
        System.out.println(al);

        al.remove(2);
        System.out.println(al);
        // Printing elements one by one
        for(int i=0; i<=al.size();i++){
            System.out.println(al.get(i)+" ");
        }
    }
}
