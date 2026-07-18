import java.util.Scanner;
public class strongNumber {
    public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int no1 = sc.nextInt();
            int no2 = sc.nextInt();

            for(int i=no1;i<=no2;i++){
                int num = i;
                int sum =0;
                while(num>0){
                    int digit = num%10;
                    int fact = 1;
                    for(int j=1;j<=digit;j++){
                        fact*=j;
                    }
                    sum+=fact;
                    num/=10;
                }
                if(sum==i){
                    System.out.println(i);
    }
}
}
}
