import javax.sound.midi.*;
import static javax.sound.midi.ShortMessage.*;

public class MiniMiniMusicApp {
    public static void main(String[] args) {
        MiniMiniMusicApp mini = new MiniMiniMusicApp();
        mini.play();
    }

    public void play() {
        try {
            //Tenta criar um sequencer e o abre
            Sequencer player = MidiSystem.getSequencer();
            player.open();

            //Tenta criar um sequence
            Sequence seq = new Sequence(Sequence.PPQ, 4);

            //Tenta criar uma track
            Track track = seq.createTrack();

            //Cria os MidiEvents e os adicionam à track
            ShortMessage msg1 = new ShortMessage();
            msg1.setMessage(NOTE_ON,1, 67, 100);
            MidiEvent noteOn = new MidiEvent(msg1, 1);
            track.add(noteOn);

            ShortMessage msg2 = new ShortMessage();
            msg2.setMessage(NOTE_OFF, 1, 67, 100);
            MidiEvent noteOff = new MidiEvent(msg2, 20);
            track.add(noteOff);

            player.setSequence(seq);

            player.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
