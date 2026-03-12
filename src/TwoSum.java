import java.util.Arrays;
import java.util.HashSet;

public class TwoSum {
    public static void main(String[] args) {
        int[] arr={12,3,4,2,1};
        System.out.println(Arrays.toString(twoSum(arr, 15)));
    }

    static int[] twoSum(int[] arr,int target){

        for (int i = 0; i < arr.length; i++) {
            for (int j = i+1; j < arr.length; j++) {
                if(arr[i]+arr[j]==target){
                    return new int[]{arr[i],arr[j]};
                }
            }
        }
        return null;
    }
}
