import java.util.Arrays;

public class Leet1929 {
    public static void main(String[] args) {
        int arr[]=new int[]{1,2,3,4,5};
        int arr1[]=new int[arr.length];
        System.arraycopy(arr, 0, arr1, 0, 5);
        int res[]=new int[arr.length*2];
        for(int i=0,j=res.length/2;i<arr.length;i++,j++){
            res[i]=arr[i];
            res[j]=arr[i];
        }
        System.out.println(Arrays.toString(res));
    }



}