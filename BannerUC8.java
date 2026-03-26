import java.util.HashMap;

public class BannerUC8 {

    // Function to print banner
    public static void printBanner(String word, HashMap<Character, String[]> map) {

        for (int i = 0; i < 5; i++) {
            StringBuilder line = new StringBuilder();

            for (char c : word.toCharArray()) {
                line.append(map.get(c)[i]).append("  ");
            }

            System.out.println(line);
        }
    }

    public static void main(String[] args) {

        HashMap<Character, String[]> map = new HashMap<>();

        // O
        map.put('O', new String[]{
                " ***** ",
                "*     *",
                "*     *",
                "*     *",
                " ***** "
        });

        // P
        map.put('P', new String[]{
                "***** ",
                "*    *",
                "***** ",
                "*     ",
                "*     "
        });

        // S
        map.put('S', new String[]{
                " *****",
                "*     ",
                " *****",
                "      *",
                " *****"
        });

        String word = "OOPS";

        // Call function
        printBanner(word, map);
    }
}