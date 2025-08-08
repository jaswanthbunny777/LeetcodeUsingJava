package MediumOnes;

public class BuyAndSellStocksForMaxProfit2_122 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] n= {7,1,5,3,6,4};
		//int[] n= {1,2,3,4,5};
		System.out.println(Stockprofit(n));
	}
	static int Stockprofit(int[] n)
	{
		int a=n[0],ind=0;
		for(int i=0;i<n.length;i++)
		{
			if(a>n[i])
			{
				a=n[i];
				ind=i;
			}
		}

		int b=a;
		for(int j=ind;j<n.length;j++)
		{
			if(b<n[j])
			{
				b=n[j];
			}
		}
		return b-a;
	}

}
