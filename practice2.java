import java.util.*;

class practice2
{
	public static void main(String args[])
	{
		Operation obj = new Operation();
		obj.Display();
	}
}

class Operation
{
	public void Display()
	{
		int i = 0; int j = 0; int iRow = 0; int iCol = 0;

		Scanner sobj = new Scanner(System.in);

		System.out.println("Enter the rows: ");
		iRow = sobj.nextInt();

		System.out.println("Enter the columns: ");
		iCol = sobj.nextInt();

		for(i = 1; i <= iRow;i++)
		{
			for(j = 1; j <= iCol; j++)
			{
				System.out.print(i+"\t");
			}
			System.out.println();
		}
	}
}

