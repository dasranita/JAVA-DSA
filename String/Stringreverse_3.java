public class Stringreverse_3 {

    public static String[] Stringreverse_3(String[] s) {

        String[] temp = new String[s.length];
        int index = 0;

        for (int i = s.length - 1; i >= 0; i--) {
            StringBuilder sb = new StringBuilder(s[i]);
            temp[index++] = sb.reverse().toString();
        }

        return temp;
    }

    public static void main(String[] args) {

        String[] arr = {"Sandipan", "Das", "Java"};

        String[] result = Stringreverse_3(arr);

        for (String str : result) {
            System.out.println(str);
        }
    }
}