import java.util.Scanner;
import java.util.concurrent.Semaphore;
public class DinningPhilosophersSemaphore{
  static int n=5;
  static Semaphore[] fork=new Semaphore[n];
  static void takeFork(int i){
   try{
      fork[i].acquire();
      fork[(i+1)%n].acquire(); 
      System.out.println("Philosopher "+(i+1)+" is Eating.");
  }
   catch(InterruptedException e){
   e.printStackTrace();
  }
}
static void putFork(int i){
  fork[i].release();
  System.out.println("Philosopher "+(i+1)+" Finished eating and released forks.");
}
public static void main(String[] args){
  Scanner sc=new Scanner (System.in);
    for (int i=0;i<n;i++){
      fork[i]=new Semaphore(1);
}
int choice,p;
 while(true){
  System.out.println("\n--Dining Philosophers Menu--");
  System.out.println("1.Philosopher wants to eat");
  System.out.println("2.Philosopher finished eating");
  System.out.println("3.Exit");
  System.out.println("Enter choice:");
  choice=sc.nextInt();
  switch(choice){
   case 1:
     System.out.println("Enter philosopher number(1-5):");
     p=sc.nextInt()-1;
     takeFork(p);
     break;
   case 2:
     System.out.print("Enter philosopher number(1-5):");
     p=sc.nextInt()-1;
     putFork(p);
     break;
  case 3:
     System.out.println("Exiting program...");
     System.exit(0);
  default:
     System.out.println("Invalid choice");
}
}
}
}