import java.util.*;

public class AnalyticsDashboard {

    HashMap<String,Integer> pageViews = new HashMap<>();
    HashMap<String,Set<String>> uniqueVisitors = new HashMap<>();
    HashMap<String,Integer> trafficSource = new HashMap<>();

    public void processEvent(String url,String userId,String source){

        pageViews.put(url,pageViews.getOrDefault(url,0)+1);

        uniqueVisitors.putIfAbsent(url,new HashSet<>());
        uniqueVisitors.get(url).add(userId);

        trafficSource.put(source,trafficSource.getOrDefault(source,0)+1);
    }

    public static void main(String[] args){

        AnalyticsDashboard dash = new AnalyticsDashboard();

        dash.processEvent("/news","user1","google");
        dash.processEvent("/news","user2","facebook");

        System.out.println(dash.pageViews);
    }
}