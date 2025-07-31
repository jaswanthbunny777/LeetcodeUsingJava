package leetcode;

public class BestTimetoBuyandSellStock121 {

	public static void main(String[] args) 
	{
		int []n= {7,6,4,3,1};
		int i=0;int j=1;int profit=0;
        while(j<  n.length)
        {
            if(n[i]<n[j])
            {
                if (profit< n[j]-n[i])
                        profit=n[j]-n[i];
                j++;
                System.out.println(profit);
            }
            else if(n[i]==n[j])
            {
                j++;
                System.out.println(profit);
            }
            else{
                i=j;j++;
                System.out.println(profit);
            }
        }
        System.out.println(profit);
	}
//	public int maxProfit(int[] n) {
//        
//    }
}
