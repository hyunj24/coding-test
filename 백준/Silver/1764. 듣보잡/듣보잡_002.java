import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        Set<String> set = new HashSet<>();
        ArrayList<String> list = new ArrayList<>();

        StringTokenizer st = new StringTokenizer(br.readLine());
        int hear = Integer.parseInt(st.nextToken());
        int see = Integer.parseInt(st.nextToken());

        for (int i = 0; i < hear; i++) {
            set.add(br.readLine());
        }
        
        for (int i = 0; i < see; i++) {
            String name = br.readLine();

            if (set.contains(name)) {
                list.add(name);
            }
        }

        Collections.sort(list);

        StringBuilder sb = new StringBuilder();
        sb.append(list.size()).append("\n");
    
        for (String name : list) {
            sb.append(name).append("\n");
        }
        
        System.out.print(sb);       
    }
}