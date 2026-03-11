package dee;

public class Palind {
//		public static void main (String [] args) {
//			int num=121;
//			int original=num;
//			int reverse=0;
//			
//			while(num !=0) {
//			int digit =num%10;
//			reverse=reverse *10+digit;
//			num=num/10;
//			}
//			if(original==reverse)
//			System.out.println("palindrome");
//			
//			else
//			System.out.println("not palindrome");
//		}
//}
//		
	public static void main(String [] args) {
		String str ="madam";
		String reverse ="";
		
		for(int i =str.length()-1;i>=0;i--) {
			reverse +=str.charAt(i);
		}
		if(str.equals(reverse))
			System.out.println("palindrome");
		else
			System.out.println("not palindrome");
	}
}
		
		