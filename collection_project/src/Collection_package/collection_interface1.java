//size(), contains(), containsAll(), isEmpty()

package Collection_package;
import java.util.*;
public class collection_interface1 {
    public static void main(String[] args){
        //size()
        Collection<Integer>c1= new ArrayList<>();
        c1.add(1);
        c1.add(2);
        c1.add(3);
        c1.add(4);
        c1.add(5);
        System.out.println("print the element:"+c1);
        System.out.println("print the size:"+c1.size());
        //contains()
        System.out.println("check elements is available:"+c1.contains(4));
        //isEmpty()
        System.out.println("check list is empty or not:"+c1.isEmpty());
        Collection<Integer>c2= new ArrayList<>();
        c2.add(10);
        c2.add(20);
        c2.add(30);
        c2.add(40);
        c2.add(50);
        c1.addAll(c2);
        System.out.println("print the  all element of both list:"+c1);
        System.out.println("check the elemnet in both list it's available or not:"+c1.containsAll(c2));


    }
}
