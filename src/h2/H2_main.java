package h2;

public class H2_main {
	
public static void main (String[]args) {
		int i=4, j=6, k=9, min=20, max=30; 
		
		if(i<j && i<k)
		{
			min=i;
		}
		else if (j<i && j<k)
		{
			min=j;
		}
		else 
		{
			min=k;
		}
		

		if(i>j && i>k)
		{
			max=i;
		}
		else if (j>i && j>k)
		{
			max=j;
		}
		else
		{
			max=k;
		}
		
		
		System.out.println("minimum:" + min);
		System.out.println("maximum:" + max);
		
		
	}

}
