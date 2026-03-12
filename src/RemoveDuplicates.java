import java.util.Arrays;
import java.util.HashSet;

public class RemoveDuplicates {
    public static void main(String[] args) {
        int[] arr={3,3,5,6,4,4,12,14,15};
        System.out.println(removeDuplicates(arr));
        System.out.println(Arrays.toString(removeDupl(arr)));
    }
    static HashSet<Integer> removeDuplicates(int[] arr){
        HashSet<Integer> hs=new HashSet<>();
        for (int j : arr) {
            hs.add(j);
        }
        return hs;
    }
    static int[] removeDupl(int[] arr){

        int i = 0;

        for(int j = 1; j < arr.length; j++){
            if(arr[i] != arr[j]){
                i++;
                arr[i] = arr[j];
            }
        }

        int[] result = new int[i+1];

        for(int k = 0; k <= i; k++){
            result[k] = arr[k];
        }

        return result;
    }

}
