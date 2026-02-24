import java.util.*;
public class GuardianTower {
    public static void main(String[] args) {
        int arr[]={16,17,4,3,5,2};
        int n=arr.length;
        ArrayList<Integer>list=new ArrayList<>();
        int max=arr[n-1];
        list.add(max);
        for(int i=n-2;i>=0;i--){
            if(arr[i]>max){
                list.add(arr[i]);
                max=arr[i];
            }
        }
        Collections.reverse(list);
        System.out.println(list);
    }
}
