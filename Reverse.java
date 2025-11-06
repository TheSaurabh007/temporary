import java.util.*;
import java.io.*;

class Reverse
{
    public static void main(String []argh)
    {
        Scanner sobj = new Scanner(System.in);
        System.out.println("Enter the string you want to Reverse :");
        String str = sobj.nextLine();
        

/*
        String s = "";

        for(int i = str.length() - 1;i >= 0;i--)
        {
            s += str.charAt(i);
        }

        System.out.println(s);
*/
        char ch;
        String result = "";

        for(int i = 0; i < str.length();i++)
        {
            ch = str.charAt(i);

            result = ch + result;
        }
        if(str.equals(result))
        {
            System.out.println("The string "+result+" is pallindrome!");
        }
        else
        {
            System.out.println("The Reversed string is : "+result);
        }
    }
}
