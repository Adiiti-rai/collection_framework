package ArrayList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ArrayListClass {
    public static void main(String[] args){
        List<Integer> list= new ArrayList<>();
        //add the element
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);
        System.out.println("print the list of number:"+list);
        // to get element
        int e=list.get(3);
        System.out.println("print the element which is at index 3:"+e);
        //add the element in between
        list.add(2,25);
        System.out.println("print the element between 1 and 2:"+list);
        //set the element
        list.set(0,5);
        System.out.println("set the element at 0 index:"+list);
        //delete element
        list.remove(3);
        System.out.println("remove the element from the list:"+list);
        //size
      int s=  list.size();
        System.out.println("find the size of the element:"+s);
        //loops
        for(int i=0;i<list.size();i++){
            System.out.println("print the element:"+list.get(i));
            //sorting
            Collections.sort(list);
            System.out.println("sort the list:"+list);
        }
    }
}
