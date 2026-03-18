import java.util.HashMap;
import java.util.Map;

public class OOPSBANNERUC8 {

    public static void main(String[] args) {

        // Centralized pattern storage
        Map<Character, String[]> patternMap = new HashMap<>();

        patternMap.put('O', new String[]{
            " *** ",
            "*   *",
            "*   *",
            "*   *",
            "*   *",
            "*   *",
            " *** "
        });

        patternMap.put('P', new String[]{
            "**** ",
            "*   *",
            "*   *",
            "**** ",
            "*    ",
            "*    ",
            "*    "
        });

        patternMap.put('S', new String[]{
            " ****",
            "*    ",
            "*    ",
            " *** ",
            "    *",
            "    *",
            "**** "
        });

        String word = "OOPS";

        // Render banner
        for (int i = 0; i < 7; i++) {
            StringBuilder line = new StringBuilder();

            for (char ch : word.toCharArray()) {
                String[] pattern = patternMap.get(ch);

                if (pattern != null) {
                    line.append(pattern[i]).append("  ");
                } else {
                    line.append("?????  "); // fallback
                }
            }

            System.out.println(line);
        }
    }
}