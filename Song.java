package class_programs;
import java.time.LocalDate; 
public class Song{
	String name,singer;
	double duration;
	LocalDate releaseDate;
	public Song(String name, String singer, double duration,LocalDate releaseDate) {
		this.name = name;
		this.singer = singer;
		this.duration = duration;
		this.releaseDate=releaseDate;
	}
	@Override
	public String toString() {
		return "Song name: "+name+"\nSong singer: "+singer+"\nDuration: "+duration+"\nReleaseDate: "+releaseDate;
	}
	public String getName() {
		return name;
	}
	public String getSinger() {
		return singer;
	}
	public double getDuration() {
		return duration;
	}
	public LocalDate getReleaseDate() {
		return releaseDate;
	}
	
	
}
