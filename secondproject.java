package day11;
import java.util.Scanner;
public class secondproject {

	public static void main(String[] args, String name1) {
		Scanner sc=new Scanner(System.in);
		int option;
		boolean acc=false;
		double amount=0;
		double subtract;
		do {
		System.out.println("Option 1:Create your account");
		System.out.println("Option 2:Check amount");
		System.out.println("Option 3:Deposit");
		System.out.println("Option 4:Withdraw");
		System.out.println("Option 5: Exit");
		System.out.println("Choice any option");
	    option=sc.nextInt();
	    switch(option) {
	    case 1:
	    	sc.nextLine();
	    	System.out.println("Enter your name");
	    	 String name=sc.nextLine();
	    	System.out.println("Enter password");
	    	int pass1=sc.nextInt();
	    	System.out.println("Enter your money");
	    	amount=sc.nextDouble();
	    	System.out.println("Your account is successfull");
	    	break;
	    case 2:
	    	if(!acc) {
	    		System.out.println("Please.. Create your own account");
	    		break;
	    		
	    	}
	    	System.out.println("your amount is"+amount);
	    	break;
	    case 3:
	    	if(!acc) {
	    		System.out.println("Please...Create your own account");
	    		break;
	    	}
	    	System.out.println("Add your amount");
	    	amount+=sc.nextDouble();
	    	break;
	    case 4:
	    	if(!acc) {
	    		System.out.println("Please... Create your own account");
	    		break;
	    	}
	    	System.out.println("You can subtract this balance"+ amount);
	    	System.out.println("Enter you subtract the amount");
	    	subtract=sc.nextDouble();
	    	if(amount>subtract) {
	    		amount-=subtract;
	    		System.out.println("Your new amount is"+amount);
	    	}
	    	else
	    		System.out.println("You have not this amount");
	    	break;
	    case 5:
	    	System.out.println("Exit......");
	    	
	    }
	   
		

	}while(option !=5);

}
}