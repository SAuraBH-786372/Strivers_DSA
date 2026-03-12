import java.util.Arrays;

public class RevArr {
    public static void main(String[] args) {
        int[] arr={12,4,1,23,7,9};
        System.out.println(Arrays.toString(rev(arr,0, arr.length-1)));
    }
    static int[] rev(int[] arr,int index,int end){
        if(index>=end) return arr;
        swap(arr,index,end);
        return rev(arr,index+1,end-1 );
    }
    static void swap(int[] arr,int a,int b){
        int temp=arr[a];
        arr[a]=arr[b];
        arr[b]=temp;
    }
}
