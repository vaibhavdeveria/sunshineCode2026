package qa_java_program;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Scanner;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.hamcrest.collection.ArrayAsIterableMatcher;

public class Prac_0515 {

	//Read data from Excel
	
	public static void read_excel_Data() throws IOException {
		
		File src = new File("/Users/a206704528/Documents/Nightlab/AutomationPrac/src/test/resources/GDPR_CCPA local.xlsx");
		
		//String src = 
		
		FileInputStream excel = new FileInputStream(src);
		
		XSSFWorkbook wb = new XSSFWorkbook(excel);
		
		XSSFSheet ws = wb.getSheet("Sheet5");
		
		for(Row rw:ws) {
			
			for(Cell cl:rw) {
				
				System.out.print(cl.getStringCellValue() + "\t");
			}
			
			System.out.println();
		}
		
		wb.close();
		excel.close();
	}
	
	public static void reverse_string_withoutMethod() {
		
		String s = "madam";
		
		char a[] = s.toCharArray();
		
		String rev = "";
		
		for(int i= a.length-1;i>=0;i--) {
			
			rev = rev+a[i];
		}
		
		if(rev.equals(s)) {
			
			System.out.println("String is Palindrome " +rev);
		}
		 
		else {
			System.out.println("String is not Palindrome " +rev);
		}
	}
	
	public static void reverse_withMethod() {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the String ");
		
		String s = sc.nextLine();
		
		String rev = "";
		
		for(int i=s.length()-1; i>=0;i--) {
			
			rev = rev+s.charAt(i);
		}
		
		if(s.equals(rev)) {
			
			System.out.println("String is Palindrome " +rev);
		}
		 
		else {
			System.out.println("String is not Palindrome " +rev);
		
		}
		
		
	}
	
	public static void reverse_usingStringBuilder() {
		
		String s = "Automation";
		
		StringBuilder sb = new StringBuilder();
		
		sb.append(s);
		
		System.out.println(sb.reverse().toString());
		
		
	}
	
	public static void count_vowel_constant() {
		
		String s = "MrVaibhavDeveria";
		
		int vowel = 0;
		int cont = 0;
		
		ArrayList<Character>al = new ArrayList<>(Arrays.asList('A','E','I','O','U','a','e','i','o','u'));
		
		for(char ch:s.toCharArray()) {
			
			if(al.contains(ch)) {
				
				vowel++;
			}
			else {
				
				cont++;
			}
		}
		
		System.out.println("total vowels are " +vowel +" total costants are " +cont);
		
		
	}
	
	public static void remove_duplicateChar() {
		
		String s = "vaibhav";
		
		LinkedHashSet<Character>lh = new LinkedHashSet<>();
		
		for(char ch:s.toCharArray()) {
			
			lh.add(ch);
		}
		
		System.out.println(lh);
	}
	
	public static void reverseEachWord() {
		
		String s = "I love Java Automation";
		
		String a [] =s.split("\s");
		
		String reverseword = "";
		
		for(String ch:a) {
			
			String rev = "";
			
			for(int i=ch.length()-1;i>=0;i--) {
				
				rev = rev+ch.charAt(i);
				
			}
			
			reverseword = reverseword+rev+" ";
		}
		
		System.out.println(reverseword);
	}
	
	public static void reverseEachWord_3rdWord() {
		
		String s = "I love Java Automation";
		
		String a[]= s.split("\s");
		
		String reversword = "";
		
		int count = 0;
		
		for(String ch:a) {
			
			String rev = "";
			
			count++;
			
			if(count==3) {
				
				for(int i=ch.length()-1;i>=0;i--) {
					
					rev = rev+ch.charAt(i);
				}
			
			}
			
			else {
				
				for(int i =0;i<ch.length();i++) {
					
					rev = rev+ch.charAt(i);
				}
				
			}
			reversword = reversword+rev+" ";
		}
		
		System.out.println(reversword);
	}
	
	public static void remove_Special_Char() {
		
		String s = "@121212*#*@#**#Vaibhav*@#*@*#";
		
		String r = s.replaceAll("[^a-zA-Z]", "");
		
		System.out.println(r);
	}
	
	public static void remove_whiteSpace() {
		
		String s = "I love Java";
		
		String s1 = s.replace("\s", "");
		
		System.out.println(s1);
		
	}
	
	public static void count_upperCase_lowerCase() {
		
		String s = "VaIbHaV";
		
		int u_count =0;
		int l_count = 0;
		
		for(Character ch:s.toCharArray()) {
			
			if(Character.isUpperCase(ch)) {
				
				u_count++;
				
			}
			
			else {
				l_count++;
			}
		}
		System.out.println(u_count);
		System.out.println(l_count);
	}
	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		//read_excel_Data();
		
		//reverse_string_withoutMethod();
		//reverse_withMethod();
		//reverse_usingStringBuilder();
		//count_vowel_constant();
		//remove_duplicateChar();
		//reverseEachWord();
		//reverseEachWord_3rdWord();
		//remove_Special_Char();
		//remove_whiteSpace();
		//count_upperCase_lowerCase();

	}

}
