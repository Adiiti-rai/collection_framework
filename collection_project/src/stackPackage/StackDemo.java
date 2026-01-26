//stack method----
//push(),peek(),pop(),search(),empty().

package stackPackage;
import java.util.Stack;
public class StackDemo {
    public static void main(String[] args) {
        Stack<Integer> s = new Stack<>();
        s.push(10);
        s.push(20);
        s.push(30);
        System.out.println("add the element:" + s);
        int n = s.peek();//view the top of the element.
        System.out.println("view the element:" + n);
        int position = s.search(20);
        if (position != -1) {
            System.out.println("search the element:" + position);
        } else {
            System.out.println("element not found");
        }
        //empty and pop
        //remove all the element
//        while(!s.empty()){
//            System.out.println("delete the  the element:"+s.pop());
//        }
//        System.out.println("stack is empty");
//pop
        s.pop();
        System.out.println("delete the top of the element:" + s);
        //empty()
        //check stack is empty or not
        if (s.isEmpty()) {
            ;
            System.out.println("stack is empty");
        } else {
            System.out.println("stack is not empty");
        }
    }
}
