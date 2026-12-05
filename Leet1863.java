import java.util.ArrayList;


public class Leet1863 {
    public static void main(String[] args) {
        int nump[]=new int[]{5,1,6};
        System.out.println( fun(nump, 0, 0, new ArrayList<>()));
    }
    public static Integer fun(int []nums,int res,int i,ArrayList<Integer> stack){

        if(i==nums.length){
            int temp=0;
            for(Integer num:stack){
                temp=temp^num;
            }
            return res+temp;
        }
        stack.add(nums[i]);
        res=fun(nums,res,i+1, stack);
        stack.removeLast();
        res=fun(nums,res,i+1, stack);
        return res;
    }
}
