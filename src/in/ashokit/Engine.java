package in.ashokit;

public class Engine 
{
	// how mean way car class call to start method 
	// 1.Inhertience 
	// 2.composition
	
	// note 
	// 1. car class tightly couple with engine class not use another class because java dosn't support multiple inheritance 
	// this is not recommands way to dev class .
	
	public int start() 
	{
		// logic
		System.out.println("engine started...!!");
		return 1;
	}
}
