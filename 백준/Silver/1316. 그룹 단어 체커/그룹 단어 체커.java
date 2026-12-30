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
                if (current == c) continue; // j 루프문으로
                else if (current != c) { //
                    if (!checker[c - 'a']) { // 새로운 알파벳
                        checker[current - 'a'] = true;
                        current = c;
                    } else continue outer; // i 루프문으로
                }    
            }

            answer++;
        }

        System.out.print(answer);
    }
}