package Arrays;

//first unsorted element [1,2,3,5,4] : output: 5
public class unsorted_ele {
    static int unsortedEle(int[] arr) {

        if(arr.length < 2) { return -1; }
        
        boolean asc = arr[0] < arr[1];
        boolean desc = arr[0] > arr[1];
      
        for(int i=0; i<arr.length-1; i++) {
            if(asc && arr[i]>arr[i+1]) {
                return arr[i];
            }

            if(desc && arr[i]<arr[i+1]) {
                return arr[i];
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] arr ={5,4,3,1,2};

        System.out.println("first unsorted ele: " + unsortedEle(arr));
    }
}
