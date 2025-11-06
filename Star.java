import java.util.*;

class Star
{
	public static void main(String arg[])
	{
		Display();
	}
	public static void Display()
	{
		int iRow = 0;
		int iCol = 0;
		int i = 0;
		int j = 0;

		System.out.println("Enter the rows: ");
		Scanner sobj = new Scanner(System.in);
		iRow = sobj.nextInt();

		System.out.println("Enter the columns: ");
		iCol = sobj.nextInt();

		for(i = 1; i <= iRow;i++)
		{
			for(j = 1; j <= iCol;j++)
			{
				System.out.print("*\t");
			}
			System.out.println();
		}
	}
}