package javaExamQuestion;

public class ReverseNumber1 {

	public static void main(String[] args) {
		int num=765;
		int rev=0;
		while(num!=0) {
			int reminder=num%10;
			rev=rev*10+reminder;
			 num=num/10;
		}
		System.out.println(rev);

	}

}
