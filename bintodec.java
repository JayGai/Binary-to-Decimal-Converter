import java.util.*;

public class Main{
    public static void bintodec(int a){
        int pow = 0;
        int b = 0;
        
        while(a>0){
            int last = a%10;
            b = b+(last* (int)Math.pow(2,pow));
            
            pow++;
            a = a/10;
        }
        System.out.print(b);
    }
        public static void main(String [] args){
            Scanner sc = new Scanner(System.in);
            int a = sc.nextInt();
            bintodec(a);
        }
    }