package javaExamQuestion;

public class stringMid {
	public String getMidchar(String str) {
		int len =str.length();
		if(len%2==0) {
			return str.charAt(len/2-1)+""+str.charAt(len/2);
		}
	else {
		return str.charAt(len/2)+ "";
	}
		
	}
	

	public static void main(String[] args) {
		stringMid str=new stringMid();
		String result=str.getMidchar("6969");
		System.out.println(result);
		

	}

}
