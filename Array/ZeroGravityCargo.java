public class ZeroGravityCargo {
    public static void main(String[] args) {
        int arr[]={0,0,1,0,3,12};
        int idx=0;

        for(int i=0;i<arr.length;i++){
            if( arr[i]!=0){
                int temp=arr[i];
                arr[i]=arr[idx];
                arr[idx]=temp;
                idx++;
            }
        }
        for(int n: arr){
            System.out.print(n+" ");
        }
    }
}
