import java.util.Arrays;

public class LeftRotate {
    public static void main(String[] args) {
        int[] arr={6,4,4,12,14,15};
        System.out.println(Arrays.toString(rotateK(arr,2)));

    }
    static int[] rotate(int[] arr){
        int[] res=new int[arr.length];
        int i=1;
        int j=0;
        while(i<arr.length) {
            res[j] = arr[i];
            i++;
            j++;
        }
            res[arr.length-1]=arr[0];

        return res;
    }
    static int[] rotateK(int[] arr, int k){
        int[] res=new int[arr.length];
        int j=0;
        for (int i = k; i < arr.length; i++) {
            res[j++]=arr[i];
        }
        for (int i = 0; i <k; i++) {
            res[j++]=arr[i];
        }
        return res;

    }

}
