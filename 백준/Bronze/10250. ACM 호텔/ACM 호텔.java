import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        int T = Integer.parseInt(br.readLine());

        for (int i = 0; i < T; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());

            int H = Integer.parseInt(st.nextToken());
            int W = Integer.parseInt(st.nextToken());
            int N = Integer.parseInt(st.nextToken());
            
            int cnt = 1;
            int j = 1;
            int k = 1;
            
            outer:
            for (j = 1; j <= W; j++) {
                for (k = 1; k <= H; k++) {
                    if (cnt == N) break outer;
                    else cnt++;
                }
            }
            String floor = Integer.toString(k);
            String room = (Integer.toString(j).length() == 1)? '0' + Integer.toString(j): Integer.toString(j);
            
            sb.append(floor + room).append('\n');
        }
        
        System.out.print(sb);
    }
}