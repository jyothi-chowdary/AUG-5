import java.util.*;
class ReverseString{
 	public static void main(String[]args){
		String name=new String("Gutlapalli");
		String rev="";
		for(int i=0;i < name.length(); i++){

			rev=name.charAt(i)+rev;
	}
	System.out.println(rev);
}
}

