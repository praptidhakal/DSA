package Arrays;
import java.util.*;

public class threeSumUnique {

    static List<List<Integer>> threeSumCalc (int[] arr, int target) {

        Set<List<Integer>> result = new HashSet<>();

        int n= arr.length;

        for(int i=0; i<n-2; i++) {
            for(int j=i+1; j<n-1; j++) {
                for(int k=j+1; k<n; k++) {
                    if(arr[i] + arr[j] + arr[k] == target) {
                        List<Integer> temp = new ArrayList<>();
                        temp.add(arr[i]);
                        temp.add(arr[j]);
                        temp.add(arr[k]);
                        Collections.sort(temp);
                        result.add(temp);

                    }
                }
            }
        }
        return new ArrayList<>(result);

    }

    public static void main(String[] args) {
        int[] arr = {1,1,3,2,2,3,4,5,2};
        int target = 6;

        List<List<Integer>> result = threeSumCalc(arr, target);
        System.out.println(result);

    } 
    
}

// TC: O(n^3)
// SC: O(k) including output
// Auxiliary SC: O(1)