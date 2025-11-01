package studentlog;

public class Main 
{
	public static void main(String[] args) 
	{
		String filePath = "scores.csv";
        Scorelog logger = new Scorelog(filePath);
        Thread t01 = new StudentT(new Student("Alice", 101, 88.5), logger);
        Thread t02 = new StudentT(new Student("Bob", 102, 91.2), logger);
        Thread t03 = new StudentT(new Student("Charlie", 103, 77.8), logger);
        t01.start();
        t02.start();
        t03.start();
        try 
        {
        	t01.join();
            t02.join();
            t03.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Every student scores logged successfully!");
    }
}