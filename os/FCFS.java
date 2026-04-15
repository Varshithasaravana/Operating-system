import java.util.*;
public class FCFS{
public static void main(String args[])
{
 Scanner obj=new Scanner(System.in);
 System.out.println("Enter the no.of elements");
 int n=obj.nextInt();
 int bt[]=new int[n];
 System.out.println("Enter"+n+"burst times:");
 for(int i=0;i<n;i++)
  {
    bt[i]=obj.nextInt();
   }
 int wt[]=new int[n];
 wt[0]=0;
 int tat[]=new int[n];
 for (int i=1;i<n;i++)
   {
      wt[i]=wt[i-1]+bt[i-1];
   }
for(int i=0;i<n;i++)
  {
     tat[i]=wt[i]+bt[i];
  }
  System.out.println("FCFS Scheduling");
   for(int i=0;i<n;i++)
    {
     System.out.println((i+1)+"\t"+bt[i]+"\t"+wt[i]+"\t"+tat[i]);
   }
}
}