package Arrays;

public class pivotIndex {
    static int findIndex(int[] arr) {
        int n= arr.length;
        int leftSum[] = new int[n];
        int rightSum[] = new int[n];

        //filling leftsum
        leftSum[0] = arr[0];
        for(int i=1; i<n; i++) {
            leftSum[i] = leftSum[i-1] + arr[i]; 
        }

        //filling rightsum
        rightSum[n-1] = arr[n-1];
        for(int i=n-2; i>=0; i--) {
            rightSum[i] = rightSum[i+1] + arr[i];
        }

        //checking for equality
        for(int i=0; i<n; i++) {
            if(leftSum[i] == rightSum[i]) {
                return i;
            }
        }

    return -1;
    }

    public static void main(String[] args) {
        int[] arr = {1,7,3,6,5,6};
        int result = findIndex(arr);
        System.out.println("Pivot Index: " + result);
    }
    
}

//TC: O(n)
//SC: O(n)

