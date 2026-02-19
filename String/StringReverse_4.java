public class StringReverse_4 {

    public static String [] StringReverse_4(String[]s)

    {

        String[] temp = new String[s.length];
        int index=0;
        for(int i=0;i<s.length;i++)
        {
            StringBuilder sb=new StringBuilder(s[i]);
            temp[index++]=sb.reverse().toString();
        }
        return temp;
    }
    public static void main(String[] args) {
        
    }
}
