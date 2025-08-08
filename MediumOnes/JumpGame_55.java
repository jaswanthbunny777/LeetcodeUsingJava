package MediumOnes;

public class JumpGame_55 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//int n[]={2,3,1,1,4};
		//int n[]={3,2,1,0,4};
		int[] n= {0};
		System.out.println(jumpOrNot(n));
	}
	static Boolean jumpOrNot(int n[])
	{
		int sum=0;
		if(n.length<2 || n[n.length-2]<=0 )
		{
			return false;
		}
		for(int i=0;i<n.length-2;i++)
		{
			sum+=n[i];
		}
		if(sum>=n.length-2) return true;
		return false;
	}

}
