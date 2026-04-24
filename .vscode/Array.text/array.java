import java.util.Arrays;
public class array {

  public static void main(String[] args) {
    int [] arr = {2,2,2,2,2,2};
    int second = Integer.MIN_VALUE;

    Arrays.sort(arr);
for(int i = arr.length-1;i>0; i--){
  if(arr[i]!=arr[i-1]){
    System.out.println(arr[i-1]);
    break;
  } else {
    System.out.println(second);
    break;
  }

}  
}
}