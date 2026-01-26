//Methods: remove(), removeAll(), retainAll(), clear()

package Collection_package;
import java.util.*;
public class Collection_interface2 {
    public static void main(String[] args){
        Collection<Integer>c1= new ArrayList<>();
        c1.add(1);
        c1.add(2);
        c1.add(3);
        c1.add(4);
        c1.add(10);
        System.out.println("print the c1 list:"+c1);
        //remove()
        System.out.println("remove the element:"+c1.remove(5));
        //System.out.println("remove the element:"+c1.remove(2));
        System.out.println("After remove():"+c1);
// removeAll()
        Collection<Integer>c2= new ArrayList<>();
        c2.add(10);
        c2.add(20);
        c2.add(30);
        c2.add(40);
        c2.add(100);
        System.out.println("print the c2 list:"+c2);
        //c1.removeAll(c2);
        System.out.println("after removeAll():"+c1);
        //retainAll() method.
        Collection<Integer>c3= new ArrayList<>();
        c3.add(100);
        c1.retainAll(c3);
        c2.retainAll(c3);
        System.out.println(" after retainAll common elemnet:"+c2);
        //clear()
        c1.clear();
        System.out.println("after clear():"+c1);




    }
}
