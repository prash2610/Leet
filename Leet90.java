import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Leet90 {
    public static void main(String[] args) {
        int num[]=new int[]{4,4,4,1,4};
        Arrays.sort(num);
        System.out.println(helper(num, 0, new ArrayList<>(), new ArrayList<>()));
    }

    public static List<List<Integer>> helper(int[] num, int curr, List<List<Integer>> finalList, List<Integer>currList){

        if(curr>=num.length){
            // if(finalList.contains(currList)){
            //     return finalList;
            // }
            finalList.add(new ArrayList<>(currList));
            return  finalList;
        }
        currList.add(num[curr]);
        helper(num, curr+1, finalList, currList);
        currList.removeLast();
        helper(num, curr+1, finalList, currList);

        return finalList;

    }

    // private static void backtrack(int[] nums, int index, List<Integer> current,
    //                        List<List<Integer>> result) {

    //     result.add(new ArrayList<>(current));

    //     for (int i = index; i < nums.length; i++) {
    //         if (i > index && nums[i] == nums[i - 1]) continue;
    //         current.add(nums[i]);

    //         backtrack(nums, i + 1, current, result);

    //         current.remove(current.size() - 1);
    //     }
    // }
}
