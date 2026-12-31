import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String[] croatia = {"c=", "c-", "d-", "lj", "nj", "s=", "z="};
        
        String str = br.readLine();
        
        int count = 0;

        for (int i = 0; i < str.length(); i++) {
            if (str.startsWith("dz=", i)) {
                i += 2;
                count++;
                continue;
            }
            
            for (String s : croatia) {
                if (str.startsWith(s, i)) {
                    i++;
                    break;
                }
            }
            
            count++;
        }

        System.out.print(count);
    }
}