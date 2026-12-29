import java.io.File;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

// Plays a .wav file again and again while you draw.
public class MusicPlayer {

    private final File song;
    private Clip clip;

    MusicPlayer(File song) {
        this.song = song;
    }

    public void play() throws Exception {
        if (clip == null) {
            Clip newClip = AudioSystem.getClip();
            try (AudioInputStream audio = AudioSystem.getAudioInputStream(song)) {
                newClip.open(audio);
            }
            clip = newClip;
        }
        clip.loop(Clip.LOOP_CONTINUOUSLY);
    }

    public void stop() {
        if (clip != null) {
            clip.stop();
        }
    }
}
