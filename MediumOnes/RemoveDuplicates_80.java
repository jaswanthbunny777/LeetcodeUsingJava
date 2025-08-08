package MediumOnes;

public class RemoveDuplicates_80 {
	static void freq(int[] n)
	{
		int r=0;
		for(int i=0;i<n.length;i++) {
			int count=0;
			Boolean b=false;
			for(int j=0;j<n.length;j++) 
			{
				if(n[i]==n[j]) {count++;b=true;}
			}
			if(b)
			{
				
			}
			
			if(count<=2) r+=count;
			else r+=2;
		}
		System.out.println(r);
	}
	
	public static void main(String[] args) {
		int n[]= {1,1,1,2,2,3};
		freq(n);
	}
}
