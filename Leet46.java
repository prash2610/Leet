import java.util.ArrayList;
import java.util.List;

public class Leet46 {
    public static void main(String[] args) {

        int[] nums = new int[] { 1, 10, 3 };
        List<List<Integer>> res = new ArrayList<>();

        // for (int i = 0; i < nums.length; i++) {
        // List<Integer> res=new ArrayList<>();
        // res.add(nums[i]);
        // }

        boolean freq[] = new boolean[nums.length];
        permuteHelper(nums, res,new ArrayList<>(), freq);

    }

    public static List<List<Integer>> permuteHelper(int[] nums, List<List<Integer>> finalRes, List<Integer> res,
            boolean[] frq) {
                if(res.size()==nums.length){
                        finalRes.add(new ArrayList<>(res));
                        return  finalRes;
                }
                for(int i=0;i<nums.length;i++){
                    if(!frq[i]){
                        frq[i]=true;
                        res.add(nums[i]);
                        permuteHelper(nums, finalRes, res, frq);
                        res.remove(res.size()-1);
                        frq[i]=false;
                    }
                }
        return finalRes;
    }
}
