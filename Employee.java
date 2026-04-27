import java.util.HashMap;
import java.util.Map;

public class Employee {
    public static void main(String[] args) {
        Map<Integer,Hcl> map=new HashMap<>();
        map.put(1, new Hcl("ankit", 4, "devoops",37006.8f));
        map.put(2, new Hcl("anima", 11, "ai",32006.8f));
        map.put(3, new Hcl("sanskar", 55, "cybersecurity",44006.8f));
        map.put(4, new Hcl("Rahul", 14, "Angular",78006.8f));
        map.put(5, new Hcl("Soumesh", 32, "cloud",88006.8f));
        map.put(6, new Hcl("ankit", 4, "datasanalytics",21006.8f));
       // System.out.println(map);
        for(Integer i:map.keySet())
        {
            if(map.get(i).getSalary()>80000)
            {
                System.out.println(map.get(i));
            }
        }



    }
    
}

