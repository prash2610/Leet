/**
 * temp
 */
public class temp {

    public static void main(String[] args) {
        int num[]=new int[]{1,2,3,2,1,5,5},ans=0;
        for(int i:num){
            System.out.println(ans^=i);
        }
    }
}