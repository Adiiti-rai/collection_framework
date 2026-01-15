//Iterator---It is an interface that is used to traverse the element
//in forward direction.
//there are three methods of iterator-----
//1.hasNext()
//2.next()
//3.remove()

package Collection_package;
import java.util.*;
public class IteratorDemo {
    public static void main(String[]args){
List<String>list= new ArrayList<>();
list.add("Aditi");
list.add("Anshu");
list.add("Tanisha");
list.add("Bharti");
        System.out.println("print the list:"+list);
        Iterator<String>it= list.iterator();
        while(it.hasNext()) {
            String val = it.next();
            System.out.println("print the traverse element:" + val);
            it.remove();
        }
            System.out.println(" after removing the current:"+list);

        }

    }

