package Arrays;
import java.util.*;

public class missingEle {
    static List<Integer> findEle(int[] arr) {

        int n=arr.length;

        List<Integer> ans = new ArrayList<>();
        for(int idx =0; idx<n; idx++) {
            //marking
            int value = Math.abs(arr[idx]);
            int pos = value - 1;

            //mark that position\
            if(arr[pos] > 0) {
                arr[pos] = -arr[pos];
            }
        }

        //travel arr and print all the pos value that you encounter
        for(int i=0; i<n; i++) {
            if(arr[i] > 0) {
                int valueAtThatIdx = i+1;
                ans.add(valueAtThatIdx);

            }
        }
        return ans;    
    }

    public static void main(String[] args) {
        
        int[] arr = {2,2,2,3,3};

        List<Integer> result = findEle(arr);
        for(int ele: result) {
            System.out.print(ele+"\t");
        }
    }    
}

//TC: O(n)
//SC: O(n)