import java.util.LinkedHashMap;
import java.util.Map;

public class TempCache {
    public static void main(String[] args) {
        Map<Integer, String> cache = new LinkedHashMap<>(2,0.75f,true){
            protected boolean removeEldestEntry(Map.Entry<Integer,String> e){
                return size()>2;
            }
        };
        cache.put(1,"A");
        cache.put(2,"B");
        cache.put(3,"C");
        System.out.println(cache);
    }
}
