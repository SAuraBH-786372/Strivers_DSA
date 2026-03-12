public class SortedArr {
    public static void main(String[] args) {
        int[] arr={3,4,5,6,7,7,12,14,15};
        System.out.println(isSorted(arr));
        System.out.println(isSortedRec(arr,0));
    }
    static boolean isSorted(int[] arr){
        int i=0;
        while(i<arr.length-1){
            if(arr[i]>arr[i+1]){
                return false;
            }
            i++;
        }
        return true;
    }
    static boolean isSortedRec(int[] arr, int index){
        if(index>=arr.length-1) return true;
        if(arr[index]>arr[index+1]) return false;
        return isSortedRec(arr,index+1);
    }
}
