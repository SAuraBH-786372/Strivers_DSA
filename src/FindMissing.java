public class FindMissing {
    public static void main(String[] args) {
        int[] arr={1,2,3,7};
        System.out.println(findmiss(arr));
    }
    static int findmiss(int[] num){
        int index=1;
        if(num==null || num.length==0) return -1;
        while(index<num.length){
            if(num[index]!=num[index-1]+1){
                return num[index-1]+1;
            }
            index++;
        }
        return num[num.length-1]+1;
    }
}
