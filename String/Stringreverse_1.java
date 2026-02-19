import java.util.*;
public class Stringreverse_1 {
    //String s= Sandipan
    //output=napidnaS


    public static String Stringreverse(String s)
    {
        StringBuilder  sb=new StringBuilder(s);
        sb.reverse();
        return sb.toString();
    }
    //uisng for loop


    public static String  StringReverseLoop(String s)
    {

        String s1 = "";
for(int i=s.length()-1;i>=0;i--)
{
s1+=s.charAt(i);
}
return s1;
    }
    public static void main(String[] args) {
      String result = Stringreverse("Sandipan");
        System.out.println(result);
    }
}
