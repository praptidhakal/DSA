package Arrays;

public class removeDup {
    static int calcSort(int[] arr) {
        int n = arr.length;
        int i=0;
        int j=1;
        
        while(j<n) {
            if(arr[i] == arr[j]) {
                j++;
            }
            else if(arr[i] != arr[j]) {
                i++;
                arr[i] = arr[j];
                j++;
            }
        }
    return i+1;
    }

    public static void main(String[] ars) {
        int[] arr = {4,4,4,5,5,5,6,7};
        int k = calcSort(arr);

        for(int i=0; i<k; i++){
            System.out.print(arr[i]+"\t");
        }
    }    
}
