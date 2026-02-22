import java.util.Scanner;

public class Sumofseries {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        long n=sc.nextInt();
        long res=n*(n+1)/2;
        System.out.println(res);

    }
}
