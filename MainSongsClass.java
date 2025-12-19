package class_programs;

import java.lang.reflect.InvocationTargetException;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;
import java.util.Stack;

public class MainSongsClass {

	public static void main(String[] args) throws InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException, NoSuchMethodException, SecurityException {

		List<Song> songs = List.of(new Song("Samajavaragamana", "Sid Sriram", 3.52, LocalDate.of(2019, 11, 2)),
	    		new Song("Butta Bomma", "Armaan Malik", 3.17, LocalDate.of(2019, 12, 24)),
	    		new Song("Inkem Inkem", "Sid Sriram", 3.45, LocalDate.of(2018, 6, 7)),
	    		new Song("Oohale", "Shreya Ghoshal", 4.32, LocalDate.of(2020, 1, 10)),
	    		new Song("Vachindamma", "Sid Sriram", 3.30, LocalDate.of(2018, 5, 21)),
	    		new Song("Darshana", "Anurag Kulkarni", 3.48, LocalDate.of(2022, 3, 20)),
	    		new Song("Naatu Naatu", "Rahul Sipligunj", 3.34, LocalDate.of(2021, 11, 10)),
	    		new Song("Srivalli", "Sid Sriram", 3.45, LocalDate.of(2021, 10, 13)),
	    		new Song("Leharaayi", "Anurag Kulkarni", 3.49, LocalDate.of(2021, 12, 1)),
	    		new Song("Kanapadava", "Yazin Nizar", 3.55, LocalDate.of(2018, 9, 30)));
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("\n\t🎵 *** RG's MUSIC PLAYER *** 🎵\\t");
		System.out.println("1. View All Songs");
		System.out.println("2. Play a Song");
		System.out.println("3. Recently Played");
		System.out.println("4. Sort Songs");
		System.out.println("5. Search Song");
		System.out.println("6. Delete Song");
		System.out.println("7. Exit");
		
		System.out.println("Enter the Class Name : (class name with :class_programs.");
		String str=sc.next();
		
		 Class<?> className = null;
		try {
			 className=Class.forName(str);
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		Object obj=className.getDeclaredConstructor().newInstance();
		
		if(obj instanceof ViewAllSongs) {
			obj=new ViewAllSongs();
			((ViewAllSongs) obj).viewSongs(songs);
		}
		if(obj instanceof PlaySong) {
			obj=new PlaySong();
			((PlaySong) obj).playSong(songs,sc);
		}
		if(obj instanceof RecentPlayedSong) {
			Stack<Song> rp=RecentPlayedSong.getRecentlyPlayed();
			RecentPlayedSong.recentsong(new Song("Butta Bomma", "Armaan Malik", 3.17, LocalDate.of(2019, 12, 24)));
			System.out.println("Recently Played Songs:");
			for (Song s : rp) {
				System.out.println(s);
			} 
		}
		if(obj instanceof SortingSongsBasedOn) {
			System.out.println("Sorting based on :\n"
					+ "1.SortByDate\n"
					+ "2.SortByDuration\n"
					+ "3.SortBySinger\n"
					+ "4.SortBySongName");
			System.out.println("Enter the Sorting Name ");
			String sortBasedOn=sc.next();
			obj=new SortingSongsBasedOn();
			((SortingSongsBasedOn) obj).sortSongs(songs,sortBasedOn);
		}
		if(obj instanceof SearchSong) {
			obj=new SearchSong();
			 System.out.println("Enter the song name to search:");
			 String songName=sc.next();
			((SearchSong) obj).searchSong(songs,songName, sc);
		}
		if(obj instanceof DeleteSong) {
			String deleteSong=sc.next();
			obj=new DeleteSong();
			((DeleteSong) obj).deleteSong(songs, deleteSong, sc);
		}
		sc.close();
	}
}
/*System.out.println("\n🎵 *** RG's MUSIC PLAYER *** 🎵");
System.out.println("1. View All Songs");
System.out.println("2. Play a Song");
System.out.println("3. Recently Played");
System.out.println("4. Sort Songs");
System.out.println("5. Search Song");
System.out.println("6. Delete Song");
System.out.println("7. Exit");
System.out.print("Choose option: ");*/
