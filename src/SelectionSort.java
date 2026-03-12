import java.util.Arrays;

public class SelectionSort {
    public static void main(String[] args) {
        int[] arr={12,3,1,23,51};
        System.out.println(Arrays.toString(selectionSort(arr)));

    }
    static int[] selectionSort(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            for (int j = i+1; j < arr.length; j++) {
                int minIndex=i;
                if(arr[j]<arr[minIndex]){
                    minIndex=j;
                    swap(arr,i,minIndex);
                }
            }
        }
        return arr;
    }
    static void swap(int[] arr,int a,int b){
        int temp=arr[a];
        arr[a]=arr[b];
        arr[b]=temp;
    }
}
