package Arrays;
import java.util.*;

public class highest_lowest_freq {
    static void calcFreq(int[] arr) {
        HashMap<Integer,Integer> table = new HashMap<>();

        //if arr is empty
        if(arr == null || arr.length==0) {
            System.out.println("Array is empty");
            return;
        }

        //calc freq
        for(int ele: arr) {
            table.put(ele, table.getOrDefault(ele, 0)+1);
        }

        int maxFreq = Integer.MIN_VALUE;
        int lowFreq= Integer.MAX_VALUE;

        for(int key: table.keySet()) {
            int currFreq = table.get(key);

            if(currFreq > maxFreq) {
                maxFreq = currFreq;
            }
            if(currFreq < lowFreq) {
                lowFreq = currFreq;
            }
        }

        for(int key: table.keySet()) {
            if(table.get(key) == maxFreq) {
                System.out.println("Higest Freq: "+ key);
            }
            if(table.get(key) == lowFreq) {
                System.out.println("Lowest Freq: "+ key);
            }
        }

    }
    
    public static void main(String[] args) {
        int[] arr = {1,1,1,2,2,2,2,1,2,3,4};
        calcFreq(arr);
    }
}

//TC: O(n)
//SC: O(n)