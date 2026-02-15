package String;
//check whether the given string is palindrome or not
public class palindromeSring {
    public static boolean ispalindrome(String str) {
        for (int i = 0; i < str.length() / 2; i++) {//here we have run a single loop therefore its time complexity would be 0(n)
            int n = str.length();//this is just for understanding purpose this is not used in interview because it just explains that the n is the length of the whole string
            if (str.charAt(i) != str.charAt(n - 1 - i)) {//n is the total length of the string and we are subtracting 1 because the string start its comparison from 0 index therefore we are subtracting 1 from it so that it can properly compare
                return false;//returning false
            }
        }
        return true;//returning true
    }
    public static void main(String[] args) {
        String str = "racecar";//if we will give space then this will be counted in false because the string also count the spaces so because of the space it will give false
        System.out.println(ispalindrome(str));
    }
}