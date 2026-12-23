package Arrays;

public class threeSum {
    static int[] threeSumCalc(int[] arr, int target) {
        int n=arr.length;

        for(int i=0; i<n-2; i++) {
            for(int j=i+1; j<n-1; j++) {
                for(int k=j+1; k<n; k++) {
                    if(arr[i] + arr[j] +arr[k] == target) {
                        return new int[]{i,j,k};
                    }
                }
            }
        }
        return new int[]{-1,-1,-1};

    }
    public static void main(String[] args) {
        int[] arr = {2,1,3,5,2,3,4};
        int target = 10;    
        int[] result = threeSumCalc(arr, target);
        System.out.println("The indices are: "+result[0]+" "+result[1]+" "+result[2]);
    }   
}

//TC: O(n^3)
//SC: O(1)
