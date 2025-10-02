package abstraction;
import implementation.Device;

public class HipHopSong extends Song {
    private String song;
    public HipHopSong(String song, Device device){
        super(device);
        this.song = song;
    }

    public void play(){
        System.out.println("Hip-Hop song:");
        device.playSong(song);
    }
}
