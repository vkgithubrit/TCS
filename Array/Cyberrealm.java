import java.util.Scanner;

public class Cyberrealm {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();

        if(str==null || str.length()==0){
            System.out.println(-1);
            return;
        }
        int res=str.charAt(0)-'0';
        for(int i=1;i<str.length();i+=2){
            char op=str.charAt(i);
            int next=str.charAt(i+1)-'0';

            if(op=='A'){
                res=res & next;
            }else if(op=='B'){
                res=res | next;
            }else if(op=='C'){
                res=res ^ next;
            }

        }
        System.out.println(res);
    }    
}
