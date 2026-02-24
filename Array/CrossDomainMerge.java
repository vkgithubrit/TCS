import java.util.HashSet;

public class CrossDomainMerge {
    public static void main(String[] args) {
        int a[]={1,2,3,4,5,6};
        int b[]={3,4,5,6,7};
        int count=0;
        // for(int i=0;i<a.length;i++){
        //     for(int j=0;j<b.length;j++){
        //         if(a[i]==b[j]){
        //             count++;
        //             break;
        //         }
        //     }
        // }
        // System.out.println("Count: "+count);

        HashSet<Integer> set=new HashSet<>();
        HashSet<Integer>common=new HashSet<>();
        for(int x: a){
            set.add(x);
        }
        for(int x: b){
            if(set.contains(x)){
                common.add(x);
            }
        }
        System.out.println("Count= "+ common.size());
    }
}
