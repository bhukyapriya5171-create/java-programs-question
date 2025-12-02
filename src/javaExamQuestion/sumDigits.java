package javaExamQuestion;

public class sumDigits {
public String getDigits(String num) {
	      int len =num.length();
	      int first=num.charAt(0)-'0';
	      int last=num.charAt(len-1)-0;
	      int sum1 =first + last;
	      int sum2=0;
	      for(int i=1;i<len-1; i++) {
	    	  sum2 +=num.charAt(i)-'0';
	      }
	    	   if (sum1 == sum2) {
	    	         return "equal";
	      }
	      else {
	          return "not equal";
	      }
     
}

	      public static void main(String[] args) {
	    	  sumDigits obj =new  sumDigits() ;
	    	  String result=obj.getDigits("765");
	    	  System.out.println(result);
	    		
	    		  
 
	    	  }
	      
	      } 
	    	  

	


