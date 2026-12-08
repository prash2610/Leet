import java.util.HashSet;
import java.util.Set;

public class Leet217 {
    public static void main(String[] args) {
        int nums[]= new int[]{1,2,3,4};
        Set<Integer> temp=new HashSet<>();
        for(int i:nums){
            if(!temp.add(i)){
                System.out.println("true");
            }
        }
        System.out.println(false);
    }
}
