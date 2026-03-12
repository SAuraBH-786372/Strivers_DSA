public class returnones {
    public static void main(String[] args) {
        int[] arr = {2,2,1,1,4,5,5};
        System.out.println(returnone(arr));

    }
    static int returnone(int[] arr){
        int xor=0;
        for (int i = 0; i < arr.length; i++) {
            xor^=arr[i];
        }
        return xor;
    }

}
