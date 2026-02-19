import java.util.*;

public class StringBuilderr {
    public static void main(String[] args) {

        StringBuilder sb = new StringBuilder();

        sb.append("h");          // add character/string
        sb.append("ello");

        sb.delete(0, 1);         // removes character at index 0

        System.out.println(sb);
    }
}