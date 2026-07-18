import java.util.Scanner;
public class primeNumber {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
            int no1 = sc.nextInt();
            int no2 = sc.nextInt();
            for(int i=no1;i<=no2;i++){
                boolean flag = true;
                for(int j=2;j<=i/2;j++){
                    if(i%j==0){
                        flag = false;
                        break;
                    }
                }
                if(flag){
                    System.out.println(i);
                }
            }
    }
}
