import java.util.*;
public class LibraryManagement {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of Books");
	int n=sc.nextInt();
        sc.nextLine();
        Library l[]= new Library[n];
	for(int i=0;i<n;i++){
            System.out.println("Enter the details of Book "+(i+1));
            String line=sc.nextLine();
            String arr[]=line.split(",");
	    int a=Integer.parseInt(arr[0]);
	    String b=arr[1];
	    String c=arr[2];
        int d=Integer.parseInt(arr[3]);
        boolean e = Boolean.parseBoolean(arr[4]);
            l[i]=new Library(a,b,c,d,e);
        }
	System.out.println("Book Details");
        for(int i=0;i<n;i++){
            l[i].display();
        }
		sc.close();
    }
}
class Library{
    int bookId;
    String title;
    String author;
    int price;
    boolean available;
	Library(int a,String b,String c,int d,boolean e){
		this.bookId=a;
		this.title=b;
		this.author=c;
		this.price=d;
		this.available=e;
	}
	void display(){
		System.out.println("Book Id: "+bookId);
		System.out.println("Title: "+title);
		System.out.println("Author: "+author);
		System.out.println("Price: "+price);
		if(available)
		    System.out.println("Availability Ststus: Available");
		else
		    System.out.println("Availability Ststus: Issued");
	}
}