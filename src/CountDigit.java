public class CountDigit {
    public static void main(String[] args) {
        System.out.println(digit(12));
        System.out.println(digit(0));
        System.out.println(digit(-124));

    }
    static int digit(int n){
        if(n<0){
            n=n*(-1);
        }
        if(n==0){
            return 1;
        }
        int count=0;
        while(n!=0){
            count++;
            n=n/10;
        }
        return count;
    }
}
