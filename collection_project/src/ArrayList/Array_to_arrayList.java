//convert array into arrayList.
package ArrayList;
import java.util.*;
public class Array_to_arrayList{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        int size= sc.nextInt();
        int[] arr= new int[size];
        for(int i=0;i<size;i++){
            arr[i]= sc.nextInt();
        }
        for(int i=0;i<size;i++){
            System.out.println(arr[i]+" ");

        }
        //convert array into arrayList
        ArrayList<Integer>list= new ArrayList<>();
        for(int num:arr) {
            list.add(num);
        }
        System.out.println(list);

    }
}