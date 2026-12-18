package Arrays;
import java.util.*;

public class mode{
    static void calcMode(int[] arr) {
        HashMap<Integer, Integer> freq = new HashMap<>();

        //calc frequency
        for(int ele: arr) {
            freq.put(ele, freq.getOrDefault(ele, 0)+1);
        }

        int maxFreq = -1;
        for(int key: freq.keySet()) {
            int currFreq = freq.get(key);

            if(currFreq > maxFreq) {
                maxFreq = currFreq;
            }
        }
        
        for(int key: freq.keySet()) {
            if(freq.get(key) == maxFreq) {
                System.out.println("Mode -> "+key);
            }
        }
        
    }

    public static void main(String[] args) {
        int[] arr ={1,2,2,3,1,1,2,3,4};
        calcMode(arr);
    }
}

//TC: O(n)
//SC: O(n)