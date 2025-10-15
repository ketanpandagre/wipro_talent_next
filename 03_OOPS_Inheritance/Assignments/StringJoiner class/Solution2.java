import java.util.StringJoiner;

public class Solution2 {
    public static void main(String[] args) {

        // --- Case i) s1 merged to s2 ---
        System.out.println("--- Case (i): s1 merged to s2 ---");

        StringJoiner s1_case1 = new StringJoiner("-");
        s1_case1.add("New York").add("London").add("Tokyo");

        StringJoiner s2_case1 = new StringJoiner("-");
        s2_case1.add("Paris").add("Sydney");

        System.out.println("s1 before merge: " + s1_case1);
        System.out.println("s2 before merge: " + s2_case1);

        s2_case1.merge(s1_case1);

        System.out.println("Result (s2 after merge): " + s2_case1);
        System.out.println();

        // --- Case ii) s2 merged to s1 ---
        System.out.println("--- Case (ii): s2 merged to s1 ---");

        StringJoiner s1_case2 = new StringJoiner("-");
        s1_case2.add("New York").add("London").add("Tokyo");

        StringJoiner s2_case2 = new StringJoiner("-");
        s2_case2.add("Paris").add("Sydney");

        System.out.println("s1 before merge: " + s1_case2);
        System.out.println("s2 before merge: " + s2_case2);
        s1_case2.merge(s2_case2);

        System.out.println("Result (s1 after merge): " + s1_case2);
    }
}
