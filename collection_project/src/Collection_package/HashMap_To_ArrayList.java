/// convert the hashmap into arrayList.

package Collection_package;
import java.util.*;
public class HashMap_To_ArrayList {
    public static void main(String[] args) {
        HashMap<String, String> h1 = new HashMap<>();
        h1.put("Aditi", "12");
        h1.put("Anshu", "14");
        h1.put("Bharti", "16");
        h1.put("Tanisha", "18");
        System.out.println("print the hashmap:" + h1);
        //getting the keyset
        Set<String> s1 = h1.keySet();
        //creating an arrayList of key
        ArrayList<String> arr = new ArrayList<String>(s1);
        for (String key : arr) {
            System.out.println(key);
        }
        System.out.println("-------------");
        //getting the set of value;
        Collection<String> s2 = h1.values();
//creating an arraylist of key
        ArrayList<String> arr2 = new ArrayList<String>(s2);
        for (String val : arr2) {
            System.out.println(val);
        }
        System.out.println("------------");
// getting the set of entry
        Set<Map.Entry<String, String>> entry = h1.entrySet();
        // creating an arraylist of entryset
        ArrayList<Map.Entry<String, String>> arr3 = new ArrayList<Map.Entry<String, String>>(entry);
        System.out.println("ArryList of key-value pair:");
        for (Map.Entry<String,String> num : arr3) {
            System.out.println(num.getKey() + " " + num.getValue());
        }
    }

    }

