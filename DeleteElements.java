import java.util.ArrayList;
import java.util.TreeMap;
public class DeleteElements {
    public void delete(TreeMap<Integer,String> d, int a, int b){
        ArrayList<Integer> removals = new ArrayList<>();
        for(int ph : d.keySet()){
            if(ph >= a && ph <= b ){
                removals.add(ph);
            }
        }
        for(int i = 0; i < removals.size(); i++){
            d.remove(removals.get(i));
        }
    }
}
