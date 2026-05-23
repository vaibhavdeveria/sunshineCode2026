package qa_java_program;

public class Palindrome {
	
	    public static String s = "madam";
	    public static String rev = "";
	    static char a[] = s.toCharArray();
	    public static void main(String[] args) {
	        for(int i=a.length-1;i>=0;i--){
	            
	            rev = rev+a[i];
	        }
	        if(s.equals(rev)){
	            System.out.println("this String is Palindrom " +rev);
	        }
	        else{
	            
	            System.out.println("String is not palindrom " +rev);
	        }

 
		// TODO Auto-generated method stub

	}

}
