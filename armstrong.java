
import java.util.*;
class Main {
    public static void main(String[] args) {
        int n;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter number");
        n=sc.nextInt();
        int armstrong=n;
        double sum=0;
        while(n!=0){
            int last=n%10;
            double cube=Math.pow(last,3);
            sum=sum+cube;
            n=n/10;
        }
        if(sum==armstrong){
            System.out.println("armstrong");
            
        }
        else{
            System.out.println("notarmstrong");
        }
    }
}
