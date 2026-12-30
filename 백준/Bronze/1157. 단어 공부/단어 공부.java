import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        String upper = br.readLine().toUpperCase();

        int[] count = new int[26]; 
        int max = 0;
        char answer = '?';

        for (int i = 0; i < upper.length(); i++) {
            char c = upper.charAt(i);
            int index = c - 'A';
            
            count[index]++;

            if (max < count[index]) {
                max = count[index];
                answer = c;
            } else if (max == count[index]) {
                answer = '?';
            }
        }
        System.out.print(answer);
    }
}