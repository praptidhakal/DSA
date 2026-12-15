package Arrays;
import java.util.Arrays;


public class intersection {
    static int[] interSection(int[] arr1, int[] arr2) {

        //when you create an int arr using new, all its elem are automatically initialized with 0.
        int[] intersec=new int[arr1.length]; //intersec has 5 ele with all initialized with 0
        int k=0;

        for(int i=0; i<arr1.length; i++) {
            for(int j=0;j<arr2.length;j++) {
                if(arr1[i]==arr2[j]) {
                    intersec[k]=arr1[i];
                    k++;
                    break;
                }
            }
        }
        return Arrays.copyOf(intersec, k); //js copies the k num of ele from the arr intersec
    }

    public static void main(String[] args) {
        int[] arr1 ={1,2,3,4,5};
        int[] arr2 = {2,4,6,8};

        int[] result = interSection(arr1, arr2);
        System.out.println("The intersection val:");
        for(int i:result) {
            System.out.print(i+"\t");
        }

    }
    
}
