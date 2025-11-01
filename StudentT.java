package studentlog;

public class StudentT extends Thread 
{
	final Student stud;
	final Scorelog logger;
    public StudentT(Student stud, Scorelog logger) 
    {
    	this.stud=stud;
	    this.logger = logger;
    }
    
    @Override
	public void run() 
    {
    	try 
    	{
    		logger.logScore(stud);
	         System.out.println(stud + " score logged.");
	    }catch (Exception e) {
	            e.printStackTrace();
	    }
    }
}
