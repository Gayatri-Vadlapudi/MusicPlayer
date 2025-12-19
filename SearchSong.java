package class_programs;

import java.util.List;
import java.util.Scanner;

public class SearchSong {

    public void searchSong(List<Song> songs, String name ,Scanner sc) {
        boolean found = false;
        for (Song s : songs) {
            if (s.getName().toLowerCase().contains(name.toLowerCase())) {
                System.out.println("🎵 Song Found: 🎵\n" + s);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Song not found!");
        }
    }
}
