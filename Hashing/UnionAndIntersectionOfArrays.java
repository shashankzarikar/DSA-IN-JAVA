// You have given two  Arrays , find the union and intersection set 

import java.util.*;

public class UnionAndIntersectionOfArrays {
    public static void main(String args[]){

        int arr1[]={1,5,7,8,5};
        int arr2[]={1,5,8,3};

        HashSet<Integer> set = new HashSet<>();

        // Union

        for(int i=0;i<arr1.length;i++){
            set.add(arr1[i]);
        }

        for(int i=0;i<arr2.length;i++){
            set.add(arr2[i]);
        }

        System.out.println("Union :"+set);

        // Intersection

        set.clear();

        for(int i=0;i<arr1.length;i++){
            set.add(arr1[i]);
        }

        System.out.print("Intersection : ");

        for(int i=0;i<arr2.length;i++){
            if(set.contains(arr2[i])){
                System.out.print(arr2[i]+" ");
                set.remove(arr2[i]);
            }
        }
    }
}
