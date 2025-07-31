package leetcode;

import java.util.Arrays;

public class ProductofArrayExceptSelf238 {

	public static void main(String[] args) 
	{
			
		int []a= {-1,1,0,-3,3};
		int []ans=new int[a.length];
		Boolean isZeroThere=false;int CountZeros=0;
		int p=1;
		for(int i=0;i<a.length;i++)
		{
			if(a[i]!=0) { p*=a[i];}
			else { isZeroThere=true;CountZeros++;}
		}
		if(!isZeroThere)
		{
			for(int i=0;i<ans.length;i++)
			{
				ans[i]=p/a[i];
			}
		}
		else
		{
			for(int i=0;i<ans.length;i++)
			{
				if(a[i]==0 && CountZeros<2)
                {
                    ans[i]=p;
                } 
				else ans[i]=0;
				
			}
		}
		System.out.println(Arrays.toString(ans));
		
	}
	
	

}
