package Arrays;

public class sort012s {
    static void sortFunc(int[] arr) {
        int n= arr.length;

        int low=0;
        int mid=0;
        int high=n-1;

        while(mid<=high) {
            if(arr[mid] == 0) {
                //swap it with low
                int temp = arr[low];
                arr[low] = arr[mid];
                arr[mid] = temp;

                low++;
                mid++;
            }

            else if(arr[mid] == 1) {
                //keep it as it is
                mid++;
            }

            else if(arr[mid] == 2) {
                //swap it with high
                int temp = arr[high];
                arr[high] = arr[mid];
                arr[mid] = temp;

                high--;
            }
        }

        System.out.println("Sorted array: ");
        for(int i:arr) {
            System.out.print(i+"\t");
        }

    }
    public static void main(String[] ars) {
        int[] arr={0,1,0,0,2,1,0,2};
        sortFunc(arr);
    }
}

// TC: O(n)
//SC: O(1)