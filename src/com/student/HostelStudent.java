package com.student;

public class HostelStudent extends RegularStudent
{
	String hostel_name;
	int room_no;
	
	public HostelStudent(String Name , String Department , int RollNo , int Age , int attendance_percentage , String class_room,String hostel_name, int room_no)
	{
		super(Name , Department , RollNo , Age , attendance_percentage , class_room);
		this.hostel_name = hostel_name;
		this.room_no = room_no;
	}
	public void payFee()
	{
		System.out.println("The Student " + Name + "paid the tuition fee + Hostel fee");
	}
}
