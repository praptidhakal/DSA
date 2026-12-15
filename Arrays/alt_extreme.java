package Arrays;

public class alt_extreme {

    static int[] altExtreme(int[] arr) {

        int n=arr.length;
        int[] result = new int[arr.length];
        int i=0;
        int j=n-1;
        int k=0;

         while(i<j) {
            result[k++] = arr[i];
            result[k++] = arr[j];
            i++;
            j--;
         }

         if(i==j) {
            result[k]=arr[i];
         }

         return result;
    }  

    public static void main(String[] args) {
        int arr[] ={1,2,3,4,5,6};
        int[] result = altExtreme(arr);
        System.out.println("Array after Alternate extreme elements: ");
        for(int i : result) {
            System.out.println(i+"\t");
        }
    }
}

//TC: O(n)
//SC: O(n)
