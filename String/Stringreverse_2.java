public class Stringreverse_2 {

    public static String [] reverseStringArray(String []s)

    {

       String[] temp = new String[s.length];
int index=0;
        for(int i=s.length-1;i>=0;i--)

        {
              temp[index++]  =s[i];
        }

        return temp;
    }
    
    public static void main(String[] args) {
         String[] arr = {"Sandipan", "Das", "Java"};

        String[] reversed = reverseStringArray(arr);

        for (String str : reversed) {
            System.out.println(str);
        }
    }
}
