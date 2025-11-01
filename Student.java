package studentlog;

public class Student 
{
	 private String names;
	 private int roll;
	 private double mark;
	 public Student(String name, int rollNo, double marks) 
	 {
		 name = names;
	     rollNo = roll;
	     marks = mark;
	 }
	 public String toCSV() 
	 {
		 return names + "," + roll + "," + mark + "\n";
	 } 
}