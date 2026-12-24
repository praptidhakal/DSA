package Arrays;
import java.util.*;

public class firstRepeatingnum {
    static void calcNum(int[] arr) {
        HashMap<Integer,Integer> freq = new HashMap<>();

        for(int ele: arr) {
            freq.put(ele, freq.getOrDefault(ele,0)+1);
        }

        /* for(int ele: freq.keySet()) {
            System.out.println(ele+"->"+freq.get(ele));
        } */

        for(int ele: arr) {
            if(freq.get(ele) > 1) {
                System.out.println(ele);
                break;
            }
        }
    }

    public static void main(String[] args) {
        int[] arr={10,5,3,4,3,5,6};
        calcNum(arr);

    } 
}
