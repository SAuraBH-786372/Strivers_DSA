import java.util.Arrays;

public class BubbleRec {
    public static void main(String[] args) {
        int[] arr={122,3,221,1,230,51};
        bubble(arr,arr.length);
        System.out.println(Arrays.toString(arr));
    }
    static void bubble(int[] arr,int index){
        if(index==1) return ;
        for (int i = 0; i < index-1; i++) {
            if(arr[i]>arr[i+1]){
                int temp=arr[i];
                arr[i]=arr[i+1];
                arr[i+1]=temp;
            }
        }
        bubble(arr,index-1);
    }
}
