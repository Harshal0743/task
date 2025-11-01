package studentlog;
import java.io.FileWriter;
import java.io.IOException;
public class Scorelog 
{
	private final String filePath;
	public Scorelog(String filePath) 
	{
        this.filePath = filePath;
    }
	public synchronized void logScore(Student student) throws IOException 
	{
        try (FileWriter writes = new FileWriter(filePath, true)) 
        {
            writes.write(student.toCSV());
        }
    }
}

