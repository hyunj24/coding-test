import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int N = Integer.parseInt(br.readLine());
        StringTokenizer st;

        List<Member> members = new ArrayList<Member>();

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            
            int a = Integer.parseInt(st.nextToken());
            String n = st.nextToken();

            members.add(new Member(a, n));
        }

        members.sort((o1, o2) -> {
            return Integer.compare(o1.age, o2.age);
        });

        StringBuilder sb = new StringBuilder();
        
        for (Member m : members) {
            sb.append(m.age).append(" ").append(m.name).append("\n");
        }

        System.out.print(sb);
    }

    static class Member {
        int age;
        String name;

        Member(int age, String name) {
            this.age = age;
            this.name = name;
        }
    }
}