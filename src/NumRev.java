public class NumRev {
    public static void main(String[] args) {
        System.out.println(reverse(-123));
    }
    static int reverse(int num){
        if(num==0) return 0;
        if(num<0)  return Math.abs(num);
        int rev =0;
        int rem;
        while(num!=0){
            rem= num %10;
            rev = rev *10+rem;
            num=num/10;
        }
        return rev;
    }
}
