public class Divisor {
    public static void main(String[] args) {
        divisor(18);
        System.out.println(GCD(12,18));
    }
    static void divisor(int n){
        for (int i = 1; i <=n/2; i++) {
            if(n%i==0){
                System.out.println(i);
            }
        }
    }
    static int GCD(int a,int b){
        if(b==0) return a;
        return GCD(b,a%b);
    }
}
