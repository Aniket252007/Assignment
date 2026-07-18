import java.util.Scanner;
public class EvenOdd {
    public static void main(String[] args) {
        
            Scanner sc = new Scanner(System.in);
            int no = sc.nextInt();
            for(int i=1;i<=no;i++){
                if(i%2==0){
                    System.out.println(i + "-> Even");
                }
                else
                    System.out.println(i + "-> ODD");
            }
}
}
