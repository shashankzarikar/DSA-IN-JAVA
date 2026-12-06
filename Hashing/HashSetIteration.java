import java.util.*;

public class HashSetIteration {
    public static void main(String args[]){
        
        HashSet<Integer> set = new HashSet<>();

        set.add(4);
        set.add(2);
        set.add(3);
        set.add(2);
        set.add(1);

        // option 1 :- using iterator 

        Iterator it =  set.iterator();

        while(it.hasNext()){
            System.out.println(it.next());
        }

        // option 2 :- Enhanced for loop ( for - each loop )

        for(Integer num : set){
            System.out.println(num);
        }

    }
    
}
