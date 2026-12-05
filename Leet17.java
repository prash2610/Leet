import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * Leet
 */
public class Leet17 {
    public static void main(String[] args) {
        ArrayList<String> res=new ArrayList<>();
        HashMap<Character, String> ht = new HashMap<>();
        ht.put('2', "abc");
        ht.put('3', "def");
        ht.put('4', "ghi");
        ht.put('5', "jkl");
        ht.put('6', "mno");
        ht.put('7', "pqrs");
        ht.put('8', "tuv");
        ht.put('9', "wxyz");
        String g = "23";
        System.out.println(fun(g,"",ht,res));
    }

    public static  List<String> fun(String path1, String com, HashMap<Character, String> ht, ArrayList<String> res) {
        if (path1.length() != 0) {
        for (Character c : ht.get(path1.charAt(0)).toCharArray()) {
                fun(path1.substring(1), com+c.toString(), ht,res);
            }
            return res;
        }
        res.add(com);
        return res;
    }
}