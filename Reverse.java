import java.util.*;
public class Reverse{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
String s=new String();
String rev=new String();
System.out.print("Enter String: ");
s=sc.nextLine();
System.out.println("Given String: "+s);
for(int i=0;i<s.length();i++){
rev=rev+s.charAt(s.length()-1-i);}

System.out.print("Reversed String: "+rev);

}
}