
public class VanishedIdentication {
    public static void main(String[] args){
        int arr[]={0,1,3,4,5};

        int n=arr.length;
        int ESum=n*(n+1)/2;

        int ASum=0;
        for(int i=0;i<n;i++){
            ASum+=arr[i];
        }
        int res=ESum-ASum;
        System.out.println(res);

    }
}
