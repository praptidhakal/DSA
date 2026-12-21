package Arrays;

public class two_distinctele {
    static int[] distinctEle(int[] arr) {
        int xor=0;

        //xor all elements to find out distinct elements
        for(int ele: arr) {
            xor^=ele;
        }

        //isolate the rightmost bit to identify the differing point
        int setbit = xor & -xor;

        //group elements: if ele & (whatever bit pos is isolated in) setBit gives 1 = group a else group b
        int a=0;
        int b=0;
        for(int ele: arr) {
            if((ele & setbit) != 0) {
                a^=ele;
            }
            else {
                b^=ele;
            }
        }

        return new int[]{a,b};
    }
    public static void main(String[] args) {
        int[] arr={2,3,1,2,3,5,2,1,2,7};
        int[] result = distinctEle(arr);
        System.out.println("Distinct elements are: "+result[0]+" and "+result[1]);
    } 
}

//TC: O(n)
//SC: O(1)