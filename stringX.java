import java.util.*;
import java.io.*;

class stringX
{
    public static void main(String []argh){
        Scanner in = new Scanner(System.in);
        int t=in.nextInt();
        int i, j, k =0;
        for( i=0;i<t;i++){
            int a = in.nextInt();
            int b = in.nextInt();
            int n = in.nextInt();
            k = 0;
            k =+a;
            
            for(j = 0; j < n ;j++)
            {
                k = ((int)Math.pow(2,i))*b + k;
                System.out.print(k+" ");
            }
            System.out.println();
        }
       
    }
}
