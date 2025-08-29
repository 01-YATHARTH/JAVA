package com.student;

public class RegularStudent extends Student
{
	int attendance_percentage;
	String class_room;
	
	public RegularStudent(String Name , String Department , int RollNo , int Age , int attendance_percentage , String class_room)
	{
		super(Name , Department , RollNo , Age);
		this.attendance_percentage = attendance_percentage;
		this.class_room = class_room;
		
	}
	public RegularStudent()
	{
		this.attendance_percentage = 0;
		this.class_room = null;
	}
	public void payFee()
	{
		System.out.println("The Student " + Name + "paid the tuition fee + Hostel fee");
	}
}
