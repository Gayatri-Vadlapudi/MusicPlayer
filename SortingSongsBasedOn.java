package class_programs;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SortingSongsBasedOn {

    public void sortSongs(List<Song> songs, String sortBasedOn) {

        // Create a sorted copy using streams
        List<Song> sortedSongs;

        switch (sortBasedOn.toLowerCase()) {
            case "sortbydate":
                sortedSongs = songs.stream()
                        .sorted(Comparator.comparing(Song::getReleaseDate))
                        .collect(Collectors.toList());
                break;
            case "sortbyduration":
                sortedSongs = songs.stream()
                        .sorted(Comparator.comparingDouble(Song::getDuration))
                        .collect(Collectors.toList());
                break;
            case "sortbysinger":
                sortedSongs = songs.stream()
                        .sorted(Comparator.comparing(Song::getSinger))
                        .collect(Collectors.toList());
                break;
            case "sortbysongname":
                sortedSongs = songs.stream()
                        .sorted(Comparator.comparing(Song::getName))
                        .collect(Collectors.toList());
                break;
            default:
                System.out.println("Invalid sorting option!");
                return;
        }

        // Print sorted songs
        System.out.println("\n🎵 Sorted Songs 🎵 \n" + sortBasedOn + " :");
       
	     songs.forEach(song-> System.out.println("-> Name: "+song.getName()+" :: Date: "+song.getReleaseDate()));
//	     IntStream.range(0, songs.size()).forEach(i -> 
//            System.out.println((i + 1) + ". " + songs.get(i).getName())
//        );
        //sortedSongs.forEach(System.out::println);
    }
}
