//convert  arrayList into array

package ArrayList;
import java.util.*;
public class ArrayList_to_Array {
    public static void main(String[] args){
        //creating the arrayList
        ArrayList<String>list= new ArrayList<>();
        list.add("Aditi");
        list.add("Anshu");
        list.add("Tanisha");
        list.add("Bharti");
        System.out.println("print the ArrayList:"+list);
        //convert the arrayList into array
        String[]arr= new String[list.size()];
        list.toArray(arr);// convert list into array.
        for(String array:arr){
            System.out.println("convert the arrayLIst into the array:"+array);
        }


    }
}
