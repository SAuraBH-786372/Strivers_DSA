public class recPalindrome {
    public static void main(String[] args) {
        String str="madam";
        if(isPal(str,0,str.length()-1)){
            System.out.println("Palindrome");
        }
        else{
            System.out.println("Not an Palindrome");
        }

    }
    static boolean isPal(String s,int start,int end){
        if(start>=end) return true;
        if(s.charAt(start)!=s.charAt(end)) return false;
        return isPal(s,start+1,end-1);

    }
}
