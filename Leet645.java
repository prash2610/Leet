public class Leet645 {
    public static void main(String[] args) {
        int nums[]=new int[]{1,3,4,4};
        boolean flag[]=new boolean[nums.length+1];
        int dub=-1,mis=1;
        for(int i=0;i<nums.length;i++){
            if(flag[nums[i]]==true){
                dub=nums[i];
                continue;
            }
            flag[nums[i]]=true;
            while(flag[mis]==true){
                if((mis=mis+1)>nums.length){
                    break;
                }
            }
            
        }   
        System.out.println(dub+" "+mis);
    }
}
