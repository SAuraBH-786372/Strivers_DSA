import java.util.HashSet;

public class MaxOnes {
    public static void main(String[] args) {
        int[] prices = {1, 0, 1, 1, 0,1};
        System.out.println(maxOnes(prices));

    }

    static int maxOnes(int[] arr){
        int count=0;
        int maxCount=0;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]!=1){
                count=0;
            }
            if(count>maxCount){
                maxCount=count;
            }
            count++;
        }
        return maxCount;
    }

}
