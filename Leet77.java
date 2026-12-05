import java.util.ArrayList;
import java.util.List;

public class Leet77 {
    public static void main(String[] args) {
        countComb(0, 4, 2, new ArrayList<>(), new ArrayList<>());
    }
    public  static  List<List<Integer>> countComb(int curr,int n, int k, ArrayList<Integer> res, List<List<Integer>> finalres){
       
        if(res.size()==k &&curr<=n){
            finalres.add(new ArrayList<>(res));
            return finalres;
        }

        for(int i=curr+1;i<=n;i++){
            curr=i;
            res.add(curr);
            countComb(curr, n, k, res, finalres);
            res.removeLast();
        }
        return finalres;
    }
}
