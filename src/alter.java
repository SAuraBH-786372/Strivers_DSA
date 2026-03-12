import java.util.Arrays;

public class alter {
    public static void main(String[] args) {
        int[] arr = {1,2,-4,-5};
        System.out.println(Arrays.toString(alterarr(arr)));
    }
    static int[] alterarr(int[] arr){
        int[] res=new int[arr.length];
        int even=0;
        int odd=1;
        for (int i = 0; i < arr.length-1; i++) {
            if(arr[i]>0){
                res[even]=arr[i];
                even+=2;
            }
            res[odd]=arr[i];
            odd+=2;
        }
        return res;
    }
}
