package in.ashokit;

public class Cars 
{
	public void drives()
	{
		// logic
		Engines eng=new Engines();
		
		int status = eng.starts();
		if (status>=1)
		{
			System.out.println("Journey Started");
		}else 
		{
			System.out.println("Engine Having Some Problem");
		}
	}
}
