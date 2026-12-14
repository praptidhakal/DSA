package Arrays;

public class multiplyby10 {
    static int[] multiplyBy10(int[] arr) {
        for(int i=0; i< arr.length; i++) { // here i represents ele not index
            arr[i] = arr[i]*10;
        }
        return arr;
    }

    public static void main(String[] args) {
        int[] arr = {10,20,30,40,50};
        int[] resultant = multiplyBy10(arr);
        for(int i : resultant) {
            System.out.println(i);
        }
    }
}

//TC : O(n)
//SC : O(1)