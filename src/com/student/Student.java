package com.student;

class Student 
{
	String Name;
	String Department;
	int RollNo;
	int Age;
	
	static String Collegename="KIET";
	
	public Student(String Name,String Department,int RollNo,int Age)
	{
		this.Name = Name;
		this.Department=Department;
		this.RollNo=RollNo;
		this.Age=Age;
		
	
	}
	public Student() 
	{
		this.Name=null;
		this.Department=null;
		this.RollNo=0;
		this.Age=0;
	}
	
	public void studying(int No_Of_Hours) 
	{
		System.out.println("The student"+Name+"is studying for"+No_Of_Hours);
	}
	public void readAndwrite() 
	{
		System.out.println("The student can read and write");
	}
	public void displayInfo() 
	{
		System.out.println("student name is "+Name);
		System.out.println("student Department is "+Department);
		System.out.println("student Age is "+Age);
		System.out.println("student RollNo is "+RollNo);
		System.out.println(" ");
		
	}
	public void payFee()
	{
		System.out.println("The student"+ Name+"paid the tutuion fee");
	}

	public static void main(String args[]) {
		Student student1 = new Student();
		Student student2 = new Student("Rohan","AI",1,19);
		//student1.Name = "Tushar Sharma";
		//student1.Age = 80;
		//student1.RollNo = 69;
		student1.displayInfo();
		
		student2.displayInfo();
		
		//System.out.println("college name is "+student2.Collegename);
		
		Student.Collegename="ABES";
//		student1.Collegename="AKG";
		//System.out.println("college name is "+student1.Collegename);
		//System.out.println("college name is "+student2.Collegename);
		
//		search(String Name , String Department);
		
	}

}