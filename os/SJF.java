import java.util.*;
public class SJF 
{
 public static void main (String[] args)
  {
     Scanner sc=new Scanner(System.in);
    System.out.println("Enter the no.of processes");
   int n=sc.nextInt();
   int bt[]=new int[n];
   System.out.println("Enter"+n+"burst times:");
   for(int i=0;i<n;i++)
   {
    bt[i]=obj.nextInt();
   }
     Arrays.sort(bt);
     int wait[]=new int[n];
     int tat[]=new int[n];
     wait[0]=0;
     for(int i=1;i<n;i++)
      {
  	wait[i]=wait[i-1]+bt[i-1];
       }
     for(int i=0;i<n;i++)
	{
          tat[i]=wait[i]+bt[i];
	}
    System.out.println("SJF scheduling");
     for(int i=0;i<n;i++)
       {
         System.out.println(bt[i]+"\t"+wait[i]+"\t"+tat[i]);
        }
  }
}