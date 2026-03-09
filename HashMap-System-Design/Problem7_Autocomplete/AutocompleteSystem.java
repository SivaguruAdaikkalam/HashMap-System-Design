import java.util.*;

public class AutocompleteSystem {

    HashMap<String,Integer> queryFreq = new HashMap<>();

    public void addQuery(String query){

        queryFreq.put(query,queryFreq.getOrDefault(query,0)+1);
    }

    public List<String> search(String prefix){

        List<String> results = new ArrayList<>();

        for(String q : queryFreq.keySet()){

            if(q.startsWith(prefix)){

                results.add(q);
            }
        }

        return results;
    }

    public static void main(String[] args){

        AutocompleteSystem system = new AutocompleteSystem();

        system.addQuery("java tutorial");
        system.addQuery("javascript guide");

        System.out.println(system.search("jav"));
    }
}