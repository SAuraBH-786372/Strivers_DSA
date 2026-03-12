public class LinearSearch {
    public static void main(String[] args) {
        int[] arr={12,31,45,6,7,98,54,23};
        int target=23;
        if(search(arr,target)!=-1){
            System.out.println("Key found at index->"+search(arr,target));
        }
        else {
            System.out.println("Key not found");
        }
    }
    static int search(int[] arr,int key){
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]==key){
                return i;
            }
        }
        return -1;
    }
}
