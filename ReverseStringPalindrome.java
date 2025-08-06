import java.util.*;
class ReverseStringPalindrome{
	public static void main(String[]args){
		String name=new String("madam");
		String rev="";
		for(int i=0;i < name.length();i++){
			rev=name.charAt(i)+rev;
		}
	System.out.println(rev);
	if(name.equals(rev)){
		System.out.println("palindrome");
	}else{
		System.out.println("Notpalindrome");
	}
}
}
