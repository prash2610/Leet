import java.util.ArrayList;
import java.util.List;

public class Leet22 {
    public static void main(String[] args) {
        int n = 3;
        int open = 0;
        int close = 0;
        String com = "";
        ArrayList<String> res = new ArrayList<>();
        fun1(open, close, n, com, res);

    }

    public static List<String> fun1(int open, int close, int n, String com, ArrayList<String> res) {
        if(close==n && open==n){
            res.add(com);
            return res;

        }
        if (open < n) {
            fun1(open + 1, close, n, com + "(", res);
            // return res;
        }
        if (close < open) {
            fun1(open, close + 1, n, com + ")", res);
            // return res;
        }

        // if(close<open){
        // fun1(open, close+1, n, com+")",res);
        // }
        return res;
    }
}
