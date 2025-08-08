package MediumOnes;

public class ReverseWords_161 {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		System.out.println(reverseWords("the sky is blue"));
	}
	//Input: s = "the sky is blue" Output: "blue is sky the"
	public static String reverseWords(String s) 
	{
		StringBuilder sb=new StringBuilder();
		String s1="";
		for(int i=s.length()-1;i>=0;i--)
		{
			if(s.charAt(i)!=' ') s1=s.charAt(i)+s1;
			else 
			{
				s1+=" ";
				sb.append(s1);
				s1="";
			}
			
			if(i==0)
			{
				sb.append(s1);
			}
		}
		return sb.toString();
	}
}
