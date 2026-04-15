import java.util.Scanner;
public class FCFS2{
	public static void main (String[] args){
	    Scanner sc = new Scanner(System.in);
	    System.out.println("Enter number of processes:");
	    int n= sc.nextInt();
	    int[] bt=new int[n];
	    int[] wt=new int[n];
	    int[] tat=
