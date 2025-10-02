package abstraction;
import implementation.Device;

public class ClassicSong extends Song {
    private String song;
    public ClassicSong(String song, Device device) {
        super(device);
        this.song = song;
    }
    public void play() {
        System.out.println("Classic song:");
        device.playSong(song);
    }
}
