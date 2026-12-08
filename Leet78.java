import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Leet78 {
    public static void main(String[] args) {
        int num[]=new int[]{1,2,2};
        helper(num, 0, new ArrayList<>(), new ArrayList<>());
        System.out.println();
    }

    public static List<List<Integer>> helper(int[] num, int curr, List<List<Integer>> finalList, List<Integer>currList){

        if(curr>=num.length){
            finalList.add(new ArrayList<>(currList));
            return  finalList;
        }
        currList.add(num[curr]);
        helper(num, curr+1, finalList, currList);
        currList.removeLast();
        helper(num, curr+1, finalList, currList);

        return finalList;

    }
}
