import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int N = Integer.parseInt(br.readLine());
        int answer = 0;

        outer:
        for (int i = 0; i < N; i++) {
            boolean[] checker = new boolean[26];
            String word = br.readLine();
            
            char current = word.charAt(0);
            checker[current - 'a'] = true;
            
            for (int j = 1; j < word.length(); j++) { // 한 알파벳 진행
                char c = word.charAt(j);
                if (current == c) continue; // 같은 알파벳이면 다음 알파벳으로

                if (checker[c - 'a']) continue outer; // 다음 단어로

                current = c;
                checker[current - 'a'] = true;
            }    

            answer++;
        }

        System.out.print(answer);
    }
}