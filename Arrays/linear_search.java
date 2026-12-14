package Arrays;

public class linear_search {
    static void linearSearch(int[] arr, int key) {
        int count =0;
        for(int i=0; i< arr.length; i++) {
            if(key == arr[i]) {
                System.out.println("\nelement: "+key+" found at index: "+i+"\n");
                count = 1;
            }      
        }
        if(count==0) {
            System.out.println("\nelement is not present in the array\n");
        }
                
    }

    public static void main(String[] args) {
        int[] arr = {10,20,30,40,50};
        int key=30;

        linearSearch(arr, key);
    }
    
}

//time complexity: O(n)
//space complexity: 0(1)
