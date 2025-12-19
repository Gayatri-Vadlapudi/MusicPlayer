package class_programs;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PlaySong {
	public void playSong(List<Song> songs, Scanner sc) {

	    if (songs.isEmpty()) {
	        System.out.println("No songs available.");
	        return;
	    }

	    System.out.println("\n🎶 Available Songs 🎶");
	    for (int i = 0; i < songs.size(); i++) {
	        System.out.println((i + 1) + ". " + songs.get(i).getName());
	    }

	    System.out.print("\nSelect song number to play: ");
	    int choice = sc.nextInt();
	    sc.nextLine(); // consume newline

	    if (choice < 1 || choice > songs.size()) {
	        System.out.println("Invalid selection.");
	        return;
	    }

	    Song selectedSong = songs.get(choice - 1);

	    System.out.println("\n▶️ Now Playing: " + selectedSong.getName()
	            + " - " + selectedSong.getSinger());

	    // add to recently played
	    RecentPlayedSong.recentsong(selectedSong);
	}

}
