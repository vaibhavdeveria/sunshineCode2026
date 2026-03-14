package qa_java_program;

public class StringsPracs {

	
	static String s = "&#$%!@$%^&*%% hello john *$&#&#&";
	static String s1 = "  vaibhav  ";
	static String s3 = "My City is Bhopal";
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String updated =s.replaceAll("[^a-zA-Z]", "");
		System.out.println(updated.length());
		System.out.println(updated);
		String updated1 = s1.replaceAll("\s", "");
		System.out.println(s1 + s1.length());
		System.out.println(updated1 + " " +updated.length());
		
		

	}

}
