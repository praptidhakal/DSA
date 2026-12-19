package Arrays;

public class missingnum {
    static int missingNum(int[] arr) {
        int n=8;
        int xorsum=0;

        for(int i:arr) {
            xorsum ^= i;
        }

        for(int i=0; i<=n;i++){
            xorsum ^= i;
        }
    return xorsum;
    }

    public static void main(String[] args) {
        int[] arr = {5,6,0,2,3,1,8,7};
        int result = missingNum(arr);
        System.out.println("The missing num: "+result);
    }
    
}

//TC: O(n)
//SC: O(1)