import java.util.ArrayList;
import java.util.PriorityQueue;
public class AllLess {
    public ArrayList<String> allLess(PriorityQueue<String> maxHeap, int x){
        ArrayList<String> result = new ArrayList<>();
        for(String s : maxHeap){
            if(s != null){
                if(s.length() < x){
                    result.add(s);
                }
            }
        }
        return result;
    }
}
