public class StringReverse_5 {

    public static String[] SwapFirstandlast(String[] s) {

        int first = 0;
        int last = s.length - 1;

        while (first < last) {

            String temp = s[first];
            s[first] = s[last];
            s[last] = temp;

            first++;
            last--;
        }

        return s;
    }

    public static void main(String[] args) {

        String[] arr = {"Sandipan", "Das", "Java", "Code"};

        String[] result = SwapFirstandlast(arr);

        for (String str : result) {
            System.out.println(str);
        }
    }
}