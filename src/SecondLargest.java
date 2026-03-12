import java.util.Arrays;

public class SecondLargest {
    public static void main(String[] args) {
        int[] arr={3,4,5,6,7,12,3,15};
        System.out.println(secondLargest(arr));
    }
    static int secondLargest(int[] arr){
        Arrays.sort(arr);
        int i = arr.length-1;
        while( i>=0){
            if(arr[i]!=arr[i-1]){
                return arr[i-1];
            }
            else i--;
        }
        return -1;
    }
}
