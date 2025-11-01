package studentlog;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.io.*;

public class ScorelogTest 
{
	private static final String TEST_FILE = "test_scores.csv";
    @BeforeEach
    void setup() throws IOException 
    {
        File file = new File(TEST_FILE);
        if (file.exists()) 
        {
            file.delete();
        }
    }

    @Test
    @DisplayName("Test writes by multiple threads")
    void testConcurrentFileWrites() throws Exception 
    {
        Scorelog logger = new Scorelog(TEST_FILE);
        Thread t01 = new StudentT(new Student("Alice", 101, 88.5), logger);
        Thread t02 = new StudentT(new Student("Bob", 102, 91.2), logger);
        Thread t03 = new StudentT(new Student("Charlie", 103, 77.8), logger);
        t01.start();
        t02.start();
        t03.start();
        
        t01.join();
        t02.join();
        t03.join();
        assertFalse(t01.isAlive(), "Thread 1 should have finished");
        assertFalse(t02.isAlive(), "Thread 2 should have finished");
        assertFalse(t03.isAlive(), "Thread 3 should have finished");
        File file = new File(TEST_FILE);
        assertTrue(file.exists(), "File should exist after logging");

        try (BufferedReader reade = new BufferedReader(new FileReader(file))) 
        {
            long lineCount = reade.lines().count();
            assertEquals(3, lineCount, "File must contain 3 student entries");
        }
    }

    @Test
    @DisplayName("Test single student write")
    void testSingleStudentWrite() throws Exception 
    {
        Scorelog logge = new Scorelog(TEST_FILE);
        Student st = new Student("Diana", 104, 95.0);
        logge.logScore(st);

        try (BufferedReader reade = new BufferedReader(new FileReader(TEST_FILE))) 
        {
            String line = reade.readLine();
            assertNotNull(line, "Line should not be null");
            assertTrue(line.contains("Diana"), "Should contain student name");
            assertTrue(line.contains("104"), "Should contain roll number");
        }
    }
}
