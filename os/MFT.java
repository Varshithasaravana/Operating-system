import java.util.Scanner;
public class MFT{
  public static void main(String[] args){
     int totalMemory,blockSize,noOfBlocks,noOfProcess;
     int processSize;
     Scanner sc=new Scanner (System.in);
     System.out.print("Enter total memory size:");
      totalMemory=sc.nextInt();
    System.out.print("Enter total memory Size:");
    blockSize=sc.nextInt();
     noOfBlocks=totalMemory/blockSize;
    System.out.println("Total number of Blocks:"+noOfBlocks);
    System.out.println("Enter number of processes:");
    noOfProcess=sc.nextInt();
    for(int i=1;i<=noOfProcess;i++){
              System.out.println("Enter memory required for process "+i+" :");
              processSize=sc.nextInt();
              if(processSize<=blockSize&&noOfBlocks>0){
             System.out.println("Process "+i+" is allocated  memory.");
           noOfBlocks--;
        }
    }
   sc.close();
  }
}