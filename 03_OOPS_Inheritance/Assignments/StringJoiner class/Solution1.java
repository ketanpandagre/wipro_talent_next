import java.util.ArrayList;
import java.util.StringJoiner;

public class Solution1 {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();
        names.add("Peter");
        names.add("Paul");
        names.add("Mary");
        StringJoiner sj = new StringJoiner(", ", "{", "}");
        for (String name : names) {
            sj.add(name);
        }
        System.out.println(sj.toString());
    }
}
