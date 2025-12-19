package class_programs;


import java.time.LocalDate;
import java.util.Stack;

public class RecentPlayedSong {
	static Stack<Song> recentlyPlayed=new Stack<>();
	public static void recentsong(Song song) {
		recentlyPlayed.push(song);
	}
	
	 public static Stack<Song> getRecentlyPlayed() {
	        return recentlyPlayed;
	 }
//	 public static void main(String[] args) {
//		 Stack<Song> rp=RecentPlayedSong.getRecentlyPlayed();
//			RecentPlayedSong.recentsong(new Song("Butta Bomma", "Armaan Malik", 3.17, LocalDate.of(2019, 12, 24)));
//			System.out.println("Recently Played Songs:");
//	     for (Song s : rp) {
//	         System.out.println(s);
//	     } 
//	 }
	 
}
