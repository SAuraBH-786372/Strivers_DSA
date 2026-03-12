import java.util.HashSet;

public class Union {
    public static void main(String[] args) {
        int[] arr1 = {1,2,3,4,5};
        int[] arr2 = {2,3,4,4,5};
        System.out.println(union(arr1,arr2));
    }
    static HashSet<Integer> union(int[] a, int[] b){
        int[] c=new int[a.length+b.length];
        for (int i = 0; i < a.length; i++) {
            c[i]=a[i];
        }
        for (int i = a.length; i < b.length; i++) {
            c[a.length+i]=b[i];
        }
        HashSet<Integer> hs=new HashSet<>();
        for (int i = 0; i < a.length+b.length; i++) {
            hs.add(c[i]);
        }
        return hs;
    }
}
