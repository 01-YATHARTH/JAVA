package com.student;

public class TestStudent 
{
	public static void main(String[] args)
	{
		Student s1 = new Student("Rohan" , "AIML" , 67 , 20);
		System.out.println("The name of the new student is" + s1.Name);
		RegularStudent rs = new RegularStudent("riya" , "AI" , 90 , 19 ,90 , "H");
		HostelStudent hs = new HostelStudent("riya" , "AI" , 90 , 19 ,90 , "H703" , "arya" , 309);
		s1.displayInfo();
		rs.displayInfo();
		rs.payFee();
		s1.payFee();
		hs.payFee();
	}

}
