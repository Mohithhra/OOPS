import java.util.*;
public class StudentInformation {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of Students");
	int n=sc.nextInt();
        sc.nextLine();
        Student s[]= new Student[n];
	for(int i=0;i<n;i++){
            System.out.println("Enter the details of Student "+(i+1));
            String line=sc.nextLine();
            String arr[]=line.split(",");
	    String a=arr[0];
	    int b=Integer.parseInt(arr[1]);
            long c=Long.parseLong(arr[2]);
	    String d=arr[3];
            int e=Integer.parseInt(arr[4]);
            String f=arr[5];
            s[i]=new Student(a,b,c,d,e,f);
        }
	System.out.println("Student Details");
        for(int i=0;i<n;i++){
            s[i].display();
        }
		sc.close();
    }
}
class Student{
	String name;
	int age;
	long phn;
	String mail;
	int year;
	String dept;
	Student(String a,int b,long c,String d,int e,String f){
		this.name=a;
		this.age=b;
		this.phn=c;
		this.mail=d;
		this.year=e;
		this.dept=f;
	}
	void display(){
		System.out.println("Name: "+name);
		System.out.println("Age: "+age);
		System.out.println("Phone Number: "+phn);
		System.out.println("Mail id: "+mail);
		System.out.println("Year: "+year);
		System.out.println("Department: "+dept);
	}
}