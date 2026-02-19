public class Main {


    //String print & lengtyh of the string
    public static String PrintString(String s)

    {

        System.out.println(s);
       return s;
    
    }


    public static int PrintLength(String S)
    {
        
        return S.length();
    }
    public static void main(String[] args) {

       PrintString("Hello");
       PrintLength("hello");
    }
}