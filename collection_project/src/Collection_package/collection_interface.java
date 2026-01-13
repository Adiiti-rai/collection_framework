//Collection framework-> Collection Interface
//collection Methods---- .add() and .addAll()
package Collection_package;
import java.util.*;
public class collection_interface {
    public static void main(String[] args){
        //add()
        Collection<String>c1= new ArrayList<>();
        c1.add("Aditi");
        c1.add("Anshu");
        c1.add("Ankit");
        c1.add("Ankita");
        c1.add("Anshi");
        System.out.println("print the element inside the arrayList:"+c1);
        //allAdd()
        Collection<String>c2= new ArrayList<>();// in both collection we will use same type of element not different
        // if in first collection has string to in other collection should also be string because other collection expect sme type or other sub type
        // of that type of element.
        c2.add("Bharti");
        c2.add("Shivam");
        c1.addAll(c2);
        System.out.println("print the all element:"+c1);

    }
}
//Collection<String>c1= new ArrayList<>();
// here we write ArrayList not collection because collection is an interface we cant create object
// of interface that's why we write ArrayList because ArrayList is a class and class implement the interface.
