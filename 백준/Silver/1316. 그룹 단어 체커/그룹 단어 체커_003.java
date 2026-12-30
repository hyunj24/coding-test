import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int N = Integer.parseInt(br.readLine());
        int answer = 0;

        for (int i = 0; i < N; i++) {
            if (isGroupWord(br.readLine())) {
                answer++;
            }  
        }

        System.out.print(answer);
    }

    static boolean isGroupWord(String word) {
        boolean[] checker = new boolean[26];
        char prev = ' ';

        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);

            if (c == prev) continue;

            if (checker[c - 'a']) return false;

            checker[c - 'a'] = true;
            prev = c;
        }

        return true;
    }
} 