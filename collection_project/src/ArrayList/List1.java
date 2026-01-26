//remove duplicates from the list without using set.

package ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
public class List1 {
    public static void main(String[] args){
        List<Integer>list= Arrays.asList(1,2,1,3,2,4,5,6,4);
        System.out.println("print the list:"+list);
        List<Integer>result= new ArrayList<>();
        for(Integer num:list){
            if(!result.contains(num)){
                result.add(num);
            }
        }
        System.out.println("print the elements without duplicates:"+result);

    }
}

