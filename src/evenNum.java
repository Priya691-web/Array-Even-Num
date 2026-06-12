
import java.util.Scanner;

public class evenNum {
	
	public static void even(int[] ar)
	{
		for(int i=0;i<ar.length;i++)
		{
			if(ar[i]%2==0)
			{
				System.out.print(ar[i]+" ");
			}
				
		}
	}

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int N=scan.nextInt();
		int[] ar= new int[N];
		
		for(int i=0;i<ar.length;i++)
		{
			ar[i]=scan.nextInt();
		}
		
		even(ar);
		
	}

}
