public class PalindromeNum {
    public static void main(String[] args) {
        System.out.println(isPalindrome(1222321));

    }
    static boolean isPalindrome(int num){
        int start =0;
        String s=String.valueOf(num);
        int end=s.length()-1;
        while(start<end){
            if(s.charAt(start)!=s.charAt(end)){
                return false;
            }
            else {
                start++;
                end--;
            }
        }
        return true;
    }
}
