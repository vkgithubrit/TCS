public class Thechrono {
    public static void main(String[] args){
        int arr1[]={5,6,7,1,2,3,4};
        int arr2[]={2,2,2,3,1,2};
        int arr3[]={1,3,2,4};
        int arr4[]={10,10,10,10};

        System.out.println(isValidRotation(arr1));
        System.out.println(isValidRotation(arr2));
        System.out.println(isValidRotation(arr3));
        System.out.println(isValidRotation(arr4));
         
    }
    static boolean isValidRotation(int arr[]){
        int n=arr.length;
        int count=0;
        for(int i=0;i<n;i++){
            if(arr[i]>arr[(i+1)%n])
                count++;
        }
        return count<=1;

    }
}
