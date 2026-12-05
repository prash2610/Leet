import java.util.HashSet;
import java.util.Set;

public class Leet575 {
    public static void main(String[] args) {
        int n[]=new int[]{1000,1000,2,1,2,5,3,1};
        Set<Integer> s=new HashSet<>();
        int count=0;
        for(int i:n){
            if(s.add(i)){
                count+=1;
            }
        }
        int k=count/2;
        int upper=count*(count-1);
        int lower=k*(count-k);
        System.out.println(upper/lower);
        }
}
