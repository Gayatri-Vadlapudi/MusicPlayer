package class_programs;

import java.util.List;
import java.util.stream.IntStream;

public class ViewAllSongs {
	
	public void viewSongs(List<Song> songs) {
		 if (songs.isEmpty()) {
	            System.out.println("No songs available.");
	            return;
	     }
	     System.out.println("\n🎵 All Songs 🎵\n");
	     songs.forEach(song-> System.out.println("* "+song.getName()));
//	     IntStream.range(0, songs.size()).forEach(i -> 
//             System.out.println((i + 1) + ". " + songs.get(i).getName())
//         );
	}
	
}
