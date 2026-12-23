package Arrays;

public class twoSum {
    static int[] twoSumCalc(int[] arr, int target) {

        int n= arr.length;
        //all pairs
        for(int i=0; i<n-1;i++) {
            for(int j=i+1; j<n; j++) {
                if(arr[i] + arr[j] == target) {
                    return new int[]{i,j};
                }
            }
        }

        return new int[]{-1,-1};
    }
    public static void main(String[] args) {
        int[] arr = {2,1,3,5,4,6};
        int target = 10;

        int[] result = twoSumCalc(arr, target);
        System.out.println("The  indices are: "+result[0]+" and "+result[1]);
    }
    
}


//TC: O(n^2)
//SC: O(1)