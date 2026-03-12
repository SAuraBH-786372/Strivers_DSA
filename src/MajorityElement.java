public class MajorityElement {
    public static void main(String[] args) {
        int[] nums = {7, 0, 0, 1, 7, 7, 2, 7, 7};
        System.out.println(majority(nums));
    }
    static int majority(int[] arr){
        int maxcount=0;
        int element=-1;

        for (int i = 0; i < arr.length; i++) {
            int count = 0;
            for (int j = 0; j < arr.length; j++) {
                if(arr[i]==arr[j]){
                    count++;
                }
            }
            if (count > maxcount) {
                maxcount = count;
                element=arr[i];
            }
        }
        return element;
    }
}
