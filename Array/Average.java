package Array;

public class Average {
    static double getAverage(int[] arr) {
        double sum = 0;
        for(int i: arr) {
            sum += i;
        }
        int size = arr.length;
        double avg = sum/size;
        return avg;
    }

public static void main(String[] args) {
    int[] arr = {1,2,3,4,5};
    double avg = getAverage(arr);
    System.out.println("Average: " + avg);
}
}

