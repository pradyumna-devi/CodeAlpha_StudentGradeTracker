package codealpha_task1;
import java.util.Scanner;
import java.util.ArrayList;
public class StudentGradeTracker {
public static String getGrade(int marks) {
	if(marks>=90) {
		return "A";
	}
	else if(marks>=75) {
		return "B";
	}else if(marks>=50) {
		return "C";
	}
	else {
	return "Fail";
	}
}
public static void displayReport(ArrayList<Student>students) {
	int total=0;
	int highest=Integer.MIN_VALUE;
	int lowest=Integer.MAX_VALUE;
	System.out.println("\n======Student Report======");
	for(Student s:students) {
		System.out.println("Name: "+s.getName()+"|Marks: "+s.getmarks()+"|Grade: "+getGrade(s.getmarks()));
	total+=s.getmarks();
	if(s.getmarks()>highest) {
		highest=s.getmarks();
	}
	if(s.getmarks()<lowest) {
		lowest=s.getmarks();
	}
	}
	double average=(double)total/students.size();
	System.out.println("\n====Summary====");
	System.out.println("Average Marks: "+average);
	System.out.println("Highest Marks: "+highest);
	System.out.println("Lowest Marks: "+lowest);
}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		ArrayList<Student>students=new ArrayList<>();
		System.out.print("Enter Number Of Students: ");
		int n=sc.nextInt();
		sc.nextLine();
		for(int i=1;i<=n;i++) {
			System.out.println("\nStudent "+i);
			System.out.print("Enter Name: ");
			String name=sc.nextLine();
			System.out.print("Enter Marks: ");
			int marks=sc.nextInt();
			sc.nextLine();
			students.add(new Student(name,marks));
		}
		displayReport(students);
		sc.close();
}
}
