package Arrays;

public class count_num {
    static int[] countNum(int[] arr) {
        int zero_count =0;
        int one_count =0;

        for(int i : arr) {
            if(i == 0) {
                zero_count ++;
            }
            else if(i == 1) {
                one_count ++;
            }
        }

        return new int[]{zero_count, one_count};
    }

    public static void main(String[] args) {
        int[] arr = {1,1,0,0,5,0,1,0,1};

        int[] result = countNum(arr);

        System.out.println("Number of 0: "+ result[0]);
        System.out.println("Number of 1: "+ result[1]);
    }
    
    
}

//TC : O(n)
//SC : O(1)