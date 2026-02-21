import java.util.*;
public class MusicPlaylist {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of Songs");
	int n=sc.nextInt();
        sc.nextLine();
        Playlist p[]= new Playlist[n];
	for(int i=0;i<n;i++){
            System.out.println("Enter the details of Song "+(i+1));
            String line=sc.nextLine();
            String arr[]=line.split(",");
	    int a=Integer.parseInt(arr[0]);
	    String b=arr[1];
	    String c=arr[2];
        double d=Double.parseDouble(arr[3]);
        boolean e = Boolean.parseBoolean(arr[4]);
            p[i]=new Playlist(a,b,c,d,e);
        }
	System.out.println("Song Details");
        for(int i=0;i<n;i++){
            p[i].display();
        }
		sc.close();
    }
}
class Playlist{
    int songId;
    String title;
    String artist;
    double duration;
    boolean liked;
	Playlist(int a,String b,String c,double d,boolean e){
		this.songId=a;
		this.title=b;
		this.artist=c;
		this.duration=d;
		this.liked=e;
	}
	void display(){
		System.out.println("Song Id: "+songId);
		System.out.println("Title: "+title);
		System.out.println("Artist: "+artist);
		System.out.println("Duration: "+duration);
		if(liked)
		    System.out.println("Status: Liked");
		else
		    System.out.println("Status: Not Liked");
	}
}