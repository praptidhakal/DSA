package Arrays;

public class distinctele {
    static void distinctElement(int[] arr) {
        int xorSum = 0;
        for(int i : arr) {
            xorSum ^= i;
        }

        System.out.println("The distinct ele: "+ xorSum);
}

    public static void main(String[] args) {
        int[] arr ={1,2,3,2,0,1,3,5,5};
        distinctElement(arr);
    }
}

//TC: O(n)
//SC: O(1)