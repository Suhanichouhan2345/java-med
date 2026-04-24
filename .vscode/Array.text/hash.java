import java.util.HashMap;
public class hash {

    public int findPeakElement(int[] nums) {
        String nums ="AAMMITTSSIRR";
        char hash = nums.toCharArray();
        System.out.println(hash);
      char left =0;
       char right = nums.length-1;
       while(left < right){
       char mid = left + (right - left) / 2;
        if(nums[mid] > nums[mid +1]){
            right = mid;
        }else {
            left = mid +1;
        }
       }
       return right;

}
}