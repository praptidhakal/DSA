package Arrays;

public class maxEle {
    static int getMaximum(int[] arr) {
        int max = arr[0];
        for(int i: arr) {
            if(i>max) {
                max=i;
            }
        }
        return max;
   }
    
   public static void main(String[] args) {
    int[] arr = {30,20,50,40,10};
    System.out.println("Maximum element: " + getMaximum(arr));
   }
}

// TC : O(n)
//SC : O(1)
