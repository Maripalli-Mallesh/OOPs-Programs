import java.util.*;
public class Swap{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
String str1=new String();
String str2=new String();
String temp=new String();
System.out.print("Enter 2 Strings: ");
str1=sc.nextLine();
str2=sc.nextLine();
System.out.print("Before Swap: ");
System.out.print("Name1:"+str1+" Name2:"+str2);

temp=str1;
str1=str2;
str2=temp;

System.out.print("\nAfter Swap: ");
System.out.print("Name1:"+str1+" Name2:"+str2);
}}