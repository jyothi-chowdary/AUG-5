import java.util.Scanner;
import java.util.Arrays;
class  AnagramCheck{
   public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		System.out.println("enter string 1");
		String s1=sc.nextLine().toLowerCase();
		System.out.println("enter string 2");
		String s2=sc.nextLine().toLowerCase();
		s1=s1.replace(" "," ");
		s2=s2.replace(" "," ");
		if(s1.length() != s2.length()){
			System.out.println("Not Anagram");
			return;
		}
		char[] arr1=s1.toCharArray();
		char[] arr2=s2.toCharArray();
		Arrays.sort(arr1);
		Arrays.sort(arr2);
		if(Arrays.equals(arr1,arr2)){
			System.out.println("Anagram");
		}
		else{
			System.out.println("Not Anagram");
		}
	}
}

		
 


