import java.util.Arrays;

public class InsertionSort {
    public static void main(String[] args) {
        int[] arr={122,3,221,1,230,51};
        System.out.println(Arrays.toString(insertionSort(arr)));

    }
    static int[] insertionSort(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            int pivot=arr[i];
            int j=i-1;
           while(j>=0 && arr[j]>pivot){
               arr[j+1]=arr[j];
               j--;
           }
           arr[j+1]=pivot;
        }
        return arr;
    }
}
