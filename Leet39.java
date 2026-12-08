import java.util.ArrayList;
import java.util.List;

public class Leet39 {
    public static void main(String[] args) {
        int num[] = new int[] { 2, 3, 4,5 };
        List<Integer> res = new ArrayList<>();
        // res.add(2);
        // for(int i=0;i<num.length;i++){
            help(num, 0, 7, 0, res,new ArrayList<>());

        // }

    }

    public static List<List<Integer>> help(int[] num, int sum, int tar, int curr, List<Integer> res, List<List<Integer>> finalres) {
        // for (int i = curr; i < num.length; i++) {
            if (sum == tar) {
                // return sumArr?
                System.out.println(res.toString());

                finalres.add(new ArrayList<>(res));
                return finalres;
            }
            if (sum > tar ||   curr>=num.length) {
                // return res;
                // res.removeLast();
                // sum-=num[curr];
                return finalres;
            }
            res.add(num[curr]);
            help(num, sum + num[curr], tar, curr, res,finalres);
            res.removeLast();
            // sum-=num[curr];
            help(num, sum, tar, curr + 1, res,finalres);
            return finalres;
        // }
    }
}
