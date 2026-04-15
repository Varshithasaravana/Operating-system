import java.util.Scanner;
public class RoundRobin{
	public static void main (String[] args){
	    Scanner sc = new Scanner(System.in);
	    System.out.println("Enter number of processes:");
	    int n= sc.nextInt();
	    int[] burstTime=new int[n];
	    int[] remainingTime=new int[n];
            int[] waitingTime=new int[n];
            int[] turnaroundTime=new int[n];
	    System.out.println("Enter burst time for each process:");
            for(int i=0;i<n;i++){
		burstTime[i]=sc.nextInt();
		remainingTime[i]=burstTime[i];
             }
            System.out.print("Enter Time Quantum:");
	    int quantum=sc.nextInt();
            int time=0;
            boolean done;
            do{
               done=true;
               for(int i=0;i<n;i++){
		 if(remainingTime[i]>0){
			done=false;
			if(remainingTime[i]>quantum){
			   time+=remainingTime[i]-=quantum;
	        }else{
	          time +=remainingTime[i];
	 	  waitingTime[i]=time-burstTime[i];
                  remainingTime[i]=0;
                }
          }
        }
        }while(!done);

        for(int i=0;i<n;i++){
		turnaroundTime[i]=burstTime[i]+waitingTime[i];
		}
	 System.out.println("\nProcess\tBurstTime\tWaiting Time\tTurnaroundTIme");
        for(int i=0;i<n;i++){
	   System.out.println((i+1)+"\t\t"+burstTime[i]+"\t\t"+waitingTime[i]+"\t\t"+turnaroundTime[i]);
        }
          sc.close();
   }
}
         
