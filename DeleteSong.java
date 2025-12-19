package class_programs;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DeleteSong {
	public void deleteSong(List<Song> songs, String songToDelete, Scanner sc) {
	    if (songs.isEmpty()) {
	        System.out.println("No songs available to delete.");
	        return;
	    }

	    // Check if songToDelete exists
	    Song selectedSong = null;
	    for (Song song : songs) {
	        if (song.getName().equalsIgnoreCase(songToDelete)) {
	            selectedSong = song;
	            break;
	        }
	    }

	    if (selectedSong != null) {
	        System.out.print("Are you sure you want to delete \"" 
	                          + selectedSong.getName() 
	                          + "\"? (yes/no): ");
	        String confirm = sc.nextLine();
	        if (confirm.equalsIgnoreCase("yes")) {
	            songs.remove(selectedSong);
	            System.out.println(selectedSong.getName() + " is deleted successfully");
	        } else {
	            System.out.println("Deletion cancelled");
	        }
	        return; // Exit after deleting by name
	    }

	    // If songToDelete not found, show list for manual selection
	    System.out.println("\nAvailable Songs:");
	    for (int i = 0; i < songs.size(); i++) {
	        System.out.println((i + 1) + ". " + songs.get(i).getName());
	    }

	    System.out.print("\nSelect song number to delete: ");
	    int choice = sc.nextInt();
	    sc.nextLine(); // consume newline

	    if (choice < 1 || choice > songs.size()) {
	        System.out.println("Invalid selection.");
	        return;
	    }

	    selectedSong = songs.get(choice - 1);

	    System.out.print("Are you sure you want to delete \"" 
	                      + selectedSong.getName() 
	                      + "\"? (yes/no): ");
	    String confirm = sc.nextLine();

	    if (confirm.equalsIgnoreCase("yes")) {
	        songs.remove(choice - 1);
	        System.out.println(selectedSong.getName() + " is deleted successfully");
	    } else {
	        System.out.println("Deletion cancelled");
	    }
	}

		
}

