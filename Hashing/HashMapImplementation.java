import java.util.ArrayList;
import java.util.LinkedList;

public class HashMapImplementation {
    public static class HashMap<K,V>{

        private class Node{

            K key;
            V value;

            Node(K key,V value){
                this.key=key;
                this.value=value;
            }

        }

        private int size;
        private int N;
        private LinkedList<Node> buckets[];
        
        @SuppressWarnings("unchecked")
        public HashMap(){
            this.size=0;
            this.N=4;
            this.buckets=new LinkedList[4];
            for(int i=0;i<4;i++){
                buckets[i]=new LinkedList<>();

            }
        }

        private int hashFunction(K key){

            int hc=key.hashCode();

            return Math.abs(hc) % buckets.length;
        }

        private int searchInLL(K key , int bi){

            LinkedList<Node> ll = buckets[bi];
            
            for(int i=0;i<ll.size();i++){
                Node node = buckets[bi].get(i);
                if((node.key).equals(key)) return i;
            }

            return -1;
        }

        private void rehash(){

            LinkedList<Node> oldbucket[]=buckets;

            buckets = new LinkedList[2*N];
            N=N*2;
            size=0;
            for(int i=0;i<buckets.length;i++){
                buckets[i]=new LinkedList<>();
            }

            for(int i=0;i<oldbucket.length;i++){
                for(Node node : oldbucket[i]){

                    put(node.key,node.value);
                }
            }

        }

        public void put(K key , V value){

            int bi=hashFunction(key);
            int di=searchInLL(key,bi);

            if(di!=-1){
                Node node = buckets[bi].get(di);
                node.value=value;
            }
            else{
                buckets[bi].add(new Node(key,value));
                size++;
            }

            double lamda = (double) size / N;

            if(lamda > 2.0){
                rehash();
            }

        }

        public boolean containsKey(K key){
            
            int bi=hashFunction(key);
            int di=searchInLL(key,bi);

            if(di!=-1) return true;
            else return false;
        }

        public V get(K key){

            int bi=hashFunction(key);
            int di=searchInLL(key,bi);

            if(di!=-1){
                Node node = buckets[bi].get(di);
                return node.value;
            }

            else return null;
        }

        public V remove(K key){

            int bi=hashFunction(key);
            int di=searchInLL(key,bi);

            if(di!=-1){
                Node node = buckets[bi].remove(di);
                size--;
                return node.value;
            }

            else return null;
        }

        public ArrayList<K> keySet(){

            ArrayList<K> keys = new ArrayList<>();
            
            for(int i=0;i<buckets.length;i++){
                for(Node node : buckets[i]){
                    keys.add(node.key);
                }
            }
            return keys;
        }

        public boolean isEmpty(){
            return size==0;
        }

        public int size(){
            return size;
        }
    }

    public static void main(String args[]){

        HashMap<Integer, Integer> map = new HashMap<>();

    for(int i = 1; i <= 15; i++) {
        map.put(i, i * 10);
    }

    System.out.println("Size: " + map.size());
    System.out.println("Keys: " + map.keySet());
    System.out.println("Value: " + map.get(10));
}

}
