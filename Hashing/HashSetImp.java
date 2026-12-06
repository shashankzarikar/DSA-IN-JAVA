import java.util.*;

public class HashSetImp {
    public static void main(String args[]){

        HashSet<Integer> set = new HashSet<>();

        set.add(1);
        set.add(2);
        set.add(3);
        set.add(2);
        set.add(1);

        System.out.println(set);

        System.out.println(set.contains(5));

        set.remove(3);

        System.out.println(set);
    }
}
