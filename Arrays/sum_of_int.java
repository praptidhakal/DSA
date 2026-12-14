package Arrays;

//sum of +ve and -ve numbers
public class sum_of_int {
    static int[] getSum(int[] arr) {
        int pos_sum = 0;
        int neg_sum = 0;
        for(int i : arr) {
            if(i>0) {
                pos_sum += i;
            }
            else if(i<0) {
                neg_sum += i;
            }
        }
    return new int[]{pos_sum, neg_sum};
    }

    public static void main(String[] args) {
        int[] arr = {10,-5, -4, -3, -3, 5};

        int[] result = getSum(arr);
        System.out.println("sum of postive: " + result[0]);
        System.out.println("sum of negetive: " + result[1]);
    }
    
}

//TC : O(n)
//SC : O(1)