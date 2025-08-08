package MediumOnes;

public class RotateArray_189 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//int n[]={1,2,3,4,5,6,7};
		int n[]={-1,-100,3,99};
		printArray(n);
		//printArray(rotateArray(n,1));
		//printArray(rotateArray(n,2));
		printArray(rotateArray(n,2));
		
	}
	static void printArray(int[] n)
	{
		System.out.print("\n[");
		for(int i=0;i<n.length;i++)
		{
			if(i==n.length-1) System.out.print(n[i]);
			else System.out.print(n[i]+",");
		}
		System.out.print("]");
	}
	
	static int[] rotateArray(int[] n,int k)
	{
		int j=0;
		while(k>j)
		{
			int f=n[n.length-1];
			for(int i=n.length-1;i>0;i--)
			{
				n[i]=n[i-1];
			}
			n[0]=f;
			
			j++;
		}
		return n;
	}

}
