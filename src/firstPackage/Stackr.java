package firstPackage;

import java.util.Iterator;
import java.util.Stack;

public class Stackr {

    // Stack class implementation the LIFO (last in first out
    // data structure . It supports core operations like push() and pop(), along with
    // peek(), empty(), and search()
    // Stack is a subclass of vector and inherits its properties

    public static void main(String[] args) {
        Stack<String> stack = new Stack<>();
        stack.push("Kriti");
        stack.push("Kumari");
        stack.push("jha");
        stack.push("Do it best");

        // Iterator for the stack
        Iterator<String> itr = stack.iterator();

        // Printing the stack
        while(itr.hasNext()){
            System.out.println(itr.next()+" ");
        }
        System.out.println();

        stack.pop();

        // Iterator for the stack
        itr = stack.iterator();
        // Printing the stack
        while(itr.hasNext()){
            System.out.println(itr.next()+" ");
        }

    }
}
