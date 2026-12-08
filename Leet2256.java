public class Leet2256 {
    public static void main(String[] args) {
        int arr[]=new int[]{2,5,3,4,5,4};
        int sum=0,currSum=0,minDiff=Integer.MAX_VALUE,tempDiff=0,index=-1;
        int len=arr.length;
        for(int i:arr){
            sum+=i;
        }
        for(int i=0;i<arr.length;i++){
            tempDiff=Math.abs((
                (
                    currSum+=arr[i]
                )/(i+1)
                )-(
                    (
                        Math.abs(sum-currSum)
                    )/(((len-i-1)==0)?i:len-i-1)
            ));
            if(minDiff>tempDiff){
                minDiff=tempDiff;
                index=i;
            }
        }
        System.out.println(index);
    }
}
