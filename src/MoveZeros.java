import java.util.Arrays;

public class MoveZeros {
    public static void main(String[] args) {
        int[] arr={12,0,1,2,0,12};
        System.out.println(Arrays.toString(moveZeros(arr)));
    }
    static int[] moveZeros(int[] arr){
        int index=0;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]!=0){
                int temp=arr[index];
                arr[index]=arr[i];
                arr[i]=temp;
                index++;
            }

        }
        return arr;
    }
}
