package Arrays;

public class swap_alt {
    static void swapAlternate(int[] arr) {

        if(arr.length % 2 != 0) {
            System.out.println("arr must be evenly sized");
            return;
        }
        int temp;
        for(int i=0; i<arr.length-1; i+=2) {
            temp=arr[i];
            arr[i]=arr[i+1];
            arr[i+1]=temp;
        }
    }
    public static void main(String[] args) {

        int[] arr = {1,2,3,4,5,6};
        System.out.println("Ele of original array: ");
        for(int i : arr) {
            System.out.print(i+"\t");
        }

        swapAlternate(arr);
        System.out.println("\nEle of Swapped array:");
        for(int i : arr) {
            System.out.print(i+"\t");
        }
    }
    
}

//TC: O(n)
//SC: O(1)

