package leetcode;

public class NumberofZeroFilledSubarrays2348 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] a= {1,3,0,0,2,0,0,4,0};
		zeroFilledSubarray(a);
	}
	public static void zeroFilledSubarray(int[] a) {
        long conz=0;
        long tot=0;
        for(int i=0;i<a.length;i++)
        {	
            if(a[i]==0) {conz++;}
            else{
            	
                if(conz==0) conz=0;
                else if(conz==1) {tot+=conz;conz=0;}
                else  {tot+=conz+(conz * (conz - 1)) / 2;conz=0; System.out.println("tot:"+tot);}
              
            }
        }
        if(a[a.length-1] == 0)
        {
        	if(conz==1) tot+=1;
        	else if(conz>1)
        	{
        		tot+=conz+(conz * (conz - 1)) / 2;
        	}
        }
        System.out.println("tot:"+tot);
    }

}
