package qa_java_program;

public class Program_2_revString2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		/*String orig = "madam";
		
		String rev = "";
		
		char a[] = orig.toCharArray();
		
		for(int i=a.length-1;i>=0;i--) {
			
			rev = rev+a[i];
		
		}
		
		if(rev.equals(orig)) {
			
			System.out.println("String is Palindrome " +rev);
		}
		else
		{
			System.out.println("String is not Palindrome" +rev);
		}
		
		StringBuilder sb = new StringBuilder(orig);
		
		StringBuilder rev1 = sb.reverse();
		
		System.out.println("This is reverse String using StringBuilder " +rev1);*/
		
		String S = "Radar";
		
		String rev = "";
		
		for(int i = S.length()-1;i>=0;i--) {
			
			rev = rev+S.charAt(i);
		}
		System.out.println("reverse string is " +rev);
		
	}

}
