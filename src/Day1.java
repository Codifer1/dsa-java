import java.util.*;
public class Day1 {
    public static void main(String[] args) {
        //HashMap: key-> value
        Map<Character, Integer> freq = new HashMap<>();
        for (char c : "banana".toCharArray()){
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }
        System.out.println(freq); //{a=3, b=1, n=2}
        System.out.println(freq.containsKey('b')); //true

        //HashSet: only unique values
        Set<Integer> set = new HashSet<>();
        set.add(1);
        set.add(2);
        set.add(2);
        set.add(3);
        System.out.println(set.contains(2));

        //ArrayList: resizeable array
        List<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        System.out.println(list.get(1));

        //StringBuilder: use this instead of += in loops
        StringBuilder sb = new StringBuilder();
        sb.append("abc").reverse();
        System.out.println(sb);
    }
}