import java.util.*;
public class StringQue3
{
   public static void main(String x[])
   {
	Scanner xyz=new Scanner(System.in);
	System.out.println("Enter String");
	String s=xyz.nextLine();

	int vowels=0,consonent=0;

	for(int i=0;i<s.length();i++)
	{
	   char ch=s.charAt(i);
	   if( (ch>='A' && ch<='Z')||(ch>='a' && ch<='z'))
	   {
	        if ((ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')||(ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U') )
		{
		    vowels++;
		}
	        else
		{
		    consonent++;
		}
	   }
	 
	}
	System.out.println("Vowels = "+vowels+"\n"+"Consonent= "+consonent);
   }
}