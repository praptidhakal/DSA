package Arrays;
import java.util.Scanner;

public class average {
    static double getAverage(int[] arr) {
        double sum = 0;
        for(int i : arr) {
            sum += i;
        }
        int size = arr.length;
        double avg = sum / size;
        return avg;
    }

    /**
     * @param args
     */
    public static void main(String[] args) {
        final Scanner sc = new Scanner(System.in);

        System.out.println("enter arr size");
        int size = sc.nextInt();

        int[] arr = new int[size];

        System.out.println("enter arr elements: ");
        for(int i=0; i<arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("entered array ele: ");
        for(int i=0; i<arr.length; i++) {
            System.out.print(arr[i]+"\t");
        }

        System.out.println("\nAverage: " + getAverage(arr));
        
    }
}

//TC : O(n)
//SC : O(1)