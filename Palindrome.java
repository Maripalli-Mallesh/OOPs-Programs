import java.util.*;
public class Palindrome{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
String s;
System.out.print("Enter String: ");
s=sc.next();
char temp;
s=s.toLowerCase();
StringBuilder s1=new StringBuilder(s);
StringBuilder s2=new StringBuilder(s);
for(int i=0;i<(int)(s.length()/2);i++){
temp=s1.charAt(i);
s1.setCharAt(i,s1.charAt(s1.length()-1-i));
s1.setCharAt(s1.length()-1-i,temp);
}
if(s1.compareTo(s2)==0){
System.out.print("Palindrome");}
else{System.out.print("Not a Palindrome");}
}}