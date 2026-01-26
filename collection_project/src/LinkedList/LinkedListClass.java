package LinkedList;
import java.util.List;
import java.util.LinkedList;
public class LinkedListClass {
    public static void main(String[] args){
        LinkedList<Integer>list= new LinkedList<>();
        //adding
        list.add(10);
        list.add(20);
        list.add(30);
        //add at beginning
        list.addFirst(5);
        //add at the last.
        list.addLast(40);
        //add at the middle that means using index.
        list.add(3,25);
        System.out.println("print the linkedList:"+list);
        //removing
//        list.remove();//remove first element
//        list.removeFirst();
//        list.removeLast();
//        list.remove(1);// remove using index
//        System.out.println(list);
        // getElements
        int n=list.get(2);
        int m= list.getFirst();
        int o= list.getLast();
        System.out.println(n+" "+m+" "+o);
        // Queue/Deque operation.
        list.offer(50);//add the element
        System.out.println("print the element through deque method"+list);
        list.poll();//remove
        System.out.println("print the element through deque method"+list);
        list.peek();//view element
        System.out.println("print the element through deque method"+list);


    }
}
