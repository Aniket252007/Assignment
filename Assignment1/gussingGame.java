import java.util.Scanner;
public class gussingGame {
    public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int no = 27;
            boolean flag = false;
            for(int i=1;i<=5;i++){
            int n = sc.nextInt();
            if(n==no){
                System.out.println("Congratulation");
                flag = true;
                break;
            }
            else{
                if(n>no){
                    System.out.println("to high");
                }
                else{
                    System.out.println("to low");
                }
            }
            }
            if(!flag){
                System.out.println("better luck");
            } 
    }
}
