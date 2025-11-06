import java.util.*;

class Str
{
	public static void main(String args[])
	{
		 Scanner sc=new Scanner(System.in);
        String A=sc.next();
        String B=sc.next();
        /* Enter your code here. Print output to STDOUT. */
        
        int i = A.length() + B.length();
        System.out.println(i);
        
        int j = A.compareTo(B);
        System.out.println(j);
        if (j > 0)
        {
            System.err.println("Yes");
        }
        else
        {
            System.out.println("No");
        }
        
        String I = A.substring(0, 1).toUpperCase() + A.substring(1);
        String J = B.substring(0, 1).toUpperCase() + B.substring(1);
       
       System.out.println(I+" "+J);
	}
}