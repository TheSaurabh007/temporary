import java.util.*;

class Pattern1
{
	public static void main(String arg[])
	{
		Operation obj = new Operation();
		Operation.Display();
	}
}

class Operation
{
	public static void Display()
	{
		int iRow = 0;int iCol = 0;int i = 0; int j = 0;
		Scanner sobj = new Scanner(System.in);

		System.out.println("Enter the rows : ");
		iRow = sobj.nextInt();

		System.out.println("Enter the columns : ");
		iCol = sobj.nextInt();

		for(i = 1;i <= iRow;i++)
		{
			for(j = 1;j <= iCol;j++)
			{
				System.out.print(j+"\t");
			}
			System.out.println();
		}
	}
}