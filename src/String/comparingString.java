package String;   // here there are two questions 
//here it is the first question here we are comparing three string with each other and then we are finding the output
public class comparingString {
    public static void main(String[] args) {//here in this first question there is no time complexity because no loop is running here
        String s1 = "tony";
        String s2 = "tony";
        String s3 = new String("tony");
        if (s1 == s2) {
            System.out.println("Strings are equal");
        } else {
            System.out.println("Strings are not equal");
        }
        if (s1 == s3) {
            System.out.println("Strings are equal");
        } else {
            System.out.println("Strings are not equal");
        }
        //here we have to build a string builder this is a another question
        StringBuilder sb = new StringBuilder("");
        for (char ch = 'a'; ch <= 'z'; ch++) { //here the time complexity of this question is o(26) because the graph is running 26 times here to print the output
            sb.append(ch);
        }
        System.out.println(sb);
    }
}
