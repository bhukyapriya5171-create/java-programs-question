package javaExamQuestion;

public class VowelReverse {

	public String getReversedVowels(String str) {
		String vowels ="aeiouAEIOU";
	  String onlyVowels= "";
	  for(int i=0;i<str.length();i++) {
		  if(vowels.indexOf(str.charAt(i))!= -1) {
			  onlyVowels+=str.charAt(i);
			  
		  }
	  }
	   String reverse="";
	   for(int i=onlyVowels.length()-1;i>=0;i--) {
		   reverse +=onlyVowels.charAt(i);
	   }
	   return reverse ;

	}
	public static void main(String[] args) {
		
		 VowelReverse  obj=new  VowelReverse ();
		 
		 System.out.println(obj.getReversedVowels("jackspArrow"));
	}
		
	
	

}
