import java.util.*;

class practice
{ 
	public static void main(String arg[])
	{
		int iValue = 0;
		System.out.println("Enter the number : ");
		Scanner sobj = new Scanner(System.in);
		iValue = sobj.nextInt();		
		Display(iValue);
	}

	public static void Display(int iNo)
	{	
		int iCnt = 0;char ch = '\0';
		for(iCnt = 1,ch ='a'; iCnt <= iNo; iCnt++,ch++)
		{
			System.out.print(ch+"\t");
			
		}
	}
}

