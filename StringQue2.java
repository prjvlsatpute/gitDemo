import java.util.*;
public class StringQue2
{
    public static void main (String x[])
    {
	Scanner xyz=new Scanner(System.in);
	System.out.println("Enter the String ");
	String s=xyz.nextLine();
	String newstring="";
	
	for(int i=(s.length()-1);i>=0;i--)
	{
	    newstring=newstring+s.charAt(i);
	}
	
	   int res=0;
	   for(int i=0;i<s.length();i++)
	   {
		res=s.charAt(i)-newstring.charAt(i);
		if(res!=0)
		{
		   break;
		}
		
	   }
	  
	   String msg=res==0 ?"String is palindrome":"string is not palingdrome";
	   System.out.println(msg);

	
    }
}