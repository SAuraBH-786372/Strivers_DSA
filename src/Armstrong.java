public class Armstrong {
    public static void main(String[] args) {
        System.out.println(armstrong(1323));
    }
    static boolean armstrong(int n){
        int sum=0;
        int original=n;

        while(n>0){
            int digit=n%10;
            sum+=digit*digit*digit;
            n=n/10;
        }
        if(sum==original){
            return true;
        }
        return false;

    }

}
