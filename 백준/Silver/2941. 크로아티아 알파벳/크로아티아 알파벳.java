import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String str = br.readLine();
        int count = 0;

        for (int i = 0; i < str.length(); i++) {
            if (i < str.length() - 2
                && str.charAt(i) == 'd'
                && str.charAt(i + 1) == 'z'
                && str.charAt(i + 2) == '=') {
                    i += 2;
                }
            else if (i < str.length() - 1
                && str.charAt(i + 1) == '=') {
                    if (str.charAt(i) ==  'c' 
                        || str.charAt(i) ==  's' 
                        || str.charAt(i) ==  'z') {
                            i += 1;
                        }
                }
            else if (i < str.length() - 1
                && str.charAt(i + 1) == '-') {
                    if (str.charAt(i) ==  'c'
                       || str.charAt(i) ==  'd') {
                            i += 1;
                       }
                }
            else if (i < str.length() - 1
                && str.charAt(i + 1) == 'j') {
                    if (str.charAt(i) ==  'l'
                       || str.charAt(i) ==  'n') {
                            i += 1;
                       }
                }
            count++;
        }

        System.out.print(count);
    }
}