import abstraction.ClassicSong;
import abstraction.HipHopSong;
import abstraction.Song;
import implementation.Device;
import implementation.Phone;
import implementation.Soundbar;
import implementation.TV;

public class Main {
    public static void main(String[] args) {
        Device phone = new Phone();
        Device tv = new TV();
        Device sbar = new Soundbar();

        Song hipHop = new HipHopSong("Money Trees - Kendrik Lamar",phone);
        hipHop.play();
        Song classic = new ClassicSong("Fifth Symphony - Ludwig Van Beethoven",tv);
        classic.play();
        Song hipHop2 = new HipHopSong("GBP - Central Cee", sbar);
        hipHop2.play();
    }
}