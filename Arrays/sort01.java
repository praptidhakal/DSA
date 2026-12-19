package Arrays;

public class sort01{
    static int[] sortArr(int[] arr) {
        int n=arr.length;
        int i=0;
        int j=n-1;

        while (i < j) {
            if (arr[i] == 0) {
                i++;
            }
            else if (arr[j] == 1) {
                j--;
            }
            else {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        
    return arr;
    }

    public static void main(String[] args) {
        int[] arr={0,1,0,1,0,1};
        int[] result=sortArr(arr);
        for(int i: result) {
            System.out.print(i+"\t");
        }
    }
}

//TC: O(n)
//SC: O(1)