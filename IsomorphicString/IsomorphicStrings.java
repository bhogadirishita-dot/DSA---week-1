import java.util.*;

public class IsomorphicStrings {
    public static void main(String[] args) {

        String s = "egg";
        String t = "add";

        HashMap<Character, Character> map1 = new HashMap<>();
        HashMap<Character, Character> map2 = new HashMap<>();

        boolean result = true;

        for (int i = 0; i < s.length(); i++) {

            char a = s.charAt(i);
            char b = t.charAt(i);

            if (map1.containsKey(a) && map1.get(a) != b) {
                result = false;
                break;
            }

            if (map2.containsKey(b) && map2.get(b) != a) {
                result = false;
                break;
            }

            map1.put(a, b);
            map2.put(b, a);
        }

        System.out.println(result);
    }
}