package vectorPackage;
import java.util.Vector;
public class VectorDemo {
    public static void main(String[] args){
        Vector<Integer>v= new Vector<>();
        //add the element
        v.add(10);
        v.add(20);
        v.addElement(30);//legacy method
        System.out.println("add the element:"+v);
//        // remove element
//        v.remove(1);
//        v.removeElement(30);
//        System.out.println("print the vector after removing it:"+v);
        //Access element
      int n=  v.get(1);
      int m= v.elementAt(2);
        System.out.println(n+" "+m);
        //or...........
        System.out.println(v.firstElement());
        System.out.println(v.lastElement());
    }
}

//special feature of vector is Enumeration...it means read only iteration.
