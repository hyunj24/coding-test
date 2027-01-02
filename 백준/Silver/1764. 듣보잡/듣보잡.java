import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        HashMap<String, Integer> map = new HashMap<>();

        StringTokenizer st = new StringTokenizer(br.readLine());
        int hear = Integer.parseInt(st.nextToken());
        int see = Integer.parseInt(st.nextToken());

        int count = 0;
        StringBuilder sb = new StringBuilder();
        ArrayList<String> list = new ArrayList<>();

        for (int i = 0; i < hear + see; i++) {
            String name = br.readLine();
            map.put(name, map.getOrDefault(name, 0) + 1);

            if (map.get(name) >= 2) {
                count++;
                list.add(name);
            }
        }
        
        list.sort((o1, o2) -> {
           return o1.compareTo(o2); 
        });

        for (String name : list) {
            sb.append(name).append("\n");
        }
        
        System.out.print(count + "\n" + sb);       
    }
}