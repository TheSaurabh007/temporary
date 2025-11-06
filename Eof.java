import java.util.*;

class Eof
{
	public static void main(String arg[])
	{
		int i = 1;
		Scanner sobj = new Scanner(System.in);

		while(sobj.hasNext())
		{
			String s = sobj.nextLine();
			System.out.println(i+" "+s);
			i++;
		}

		sobj.close();
	}

} 