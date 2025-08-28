import java.util.*;
public class Sort{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
int n;
String temp=new String();
System.out.print("Enter n value: ");
n=sc.nextInt();
String[] names=new String[n];
System.out.println("Enter Name: ");
sc.nextLine();
for(int i=0;i<n;i++){
	names[i]=sc.nextLine();
}
for(int i=0;i<n-1;i++){
	for(int j=i+1;j<n;j++){
		if(names[i].compareTo(names[j])>0){
			temp=names[i];
			names[i]=names[j];
			names[j]=temp;
}}}
System.out.print("Sorted Names: ");
for(int i=0;i<n;i++){
	System.out.print(names[i]+" ");
}
System.out.println();
}}