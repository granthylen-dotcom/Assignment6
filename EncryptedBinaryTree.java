import java.util.ArrayList;
import java.util.List;

public class EncryptedBinaryTree {
    public static boolean EncryptedTree(int [] bt, int t){
        return search(bt, 0, 1, t);
    }
    public static boolean search(int [] bt, int dex, int curVal, int target){
        if(dex >= bt.length || bt[dex] == -1){
            return false;
        }
        if(curVal == target){
            return true;
        }
        int leftdex = 2 * dex + 1;
        int leftVal = 3 * curVal + 1;
        if(search(bt, leftdex, leftVal, target)){
            return true;
        }
        int rightDex = 2 * dex + 2;
        int rightVal = 2 * curVal + 5;
        if(search(bt, rightDex, rightVal, target)){
            return true;
        }
        return false;
    }
    public static void main(String[] args){
        int [] bt = {-2,-2,-1,-2,-1};
        System.out.println(EncryptedTree(bt,1));
    }

}
