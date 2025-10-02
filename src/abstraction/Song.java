package abstraction;
import implementation.Device;

public abstract class Song {
    protected Device device;
    protected Song(Device device) {
        this.device = device;
    }
    public abstract void play();
}
