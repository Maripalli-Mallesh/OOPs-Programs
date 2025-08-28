import java.util.*;
public class Replace{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
String s=new String();
String s1=new String();
String s2=new String();
System.out.print("Enter String: ");
s=sc.nextLine();
System.out.print("Enter String to be Replaced: ");
s1=sc.nextLine();
System.out.print("Enter String to be Kept: ");
s2=sc.nextLine();

System.out.println("Given String: "+s);
System.out.println("Replaced String: "+s.replace(s1,s2));
}}