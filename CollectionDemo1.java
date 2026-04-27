import java.util.HashMap;
import java.util.Map;

public class CollectionDemo1 {
    public static void main(String[] args) {
        Map<Integer,String> map=new HashMap<>();
       /*  map.put(1, "Ankita");
        map.put(2, "Lokesh");
        map.put(3,"rashmita");
        map.put(4,"uday");
        System.out.println(map);
        System.out.println(map.get(2));*/
        map.put(1,"mumbai");
        map.put(2,"Delhi");
                map.put(3,"chennai");
                map.put(4, "Kolakata");
                        map.put(null,"null");
                        System.out.println(map);
                        for(Integer i:map.keySet())
                        {
                           System.out.println("key :"+i+"  "+"value : "+map.get(i));
                        }
            map.remove(null);
            System.out.println(map);



    }
}
