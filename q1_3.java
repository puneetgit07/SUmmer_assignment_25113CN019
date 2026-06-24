import java.util.*;
public class q1_3{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = sc.nextInt();
        int fact=1;
        if(n<0){
            System.out.print("FACTORIAL IS NOT EXIST");
        }
        else{
            for(int i=1;i<=n;i++){
                fact = fact*i;
            }
            System.out.print(fact);
        }
    }
}
