import java.util.*;

class practice4
{
	public static void main(String args[])
	{
		int i , j = 0;
		Scanner sobj = new Scanner(System.in);

		System.out.println("Enter the rows: ");
		i = sobj.nextInt();

		System.out.println("Enter the columns: ");
		j = sobj.nextInt();

		Operation obj = new Operation();

		obj.Display(i,j);
	}
}

class Operation
{
	public void Display(int iRow,int iCol)
	{
		int i, j = 0;

		for(i = 1; i <= iRow;i++)
		{
			for (j = 1; j <= iCol;j++)
			{
				if((i % 2 )== 0)
				{
					System.out.print("*"+"\t");
				}
				else
				{
					System.out.print("#"+"\t");
				}
			}
			System.out.println();
		}
	}
}