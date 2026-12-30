import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        String str = br.readLine();
        String upper = str.toUpperCase();

        HashMap<Character, Integer> map = new HashMap<>();
        int max = 0;
        char answer = 'a';

        for (int i = 0; i < upper.length(); i++) {
            char c = upper.charAt(i);

            map.put(c, map.getOrDefault(c, 0) + 1);

            if (max < map.get(c)) {
                max = map.get(c);
                answer = c;
            } else if (max == map.get(c)) {
                answer = '?';
            }
        }
        System.out.print(answer);
    }
}