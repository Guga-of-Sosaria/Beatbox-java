import javax.sound.midi.*;
import static javax.sound.midi.ShortMessage.*;

public class MiniMusicPlayer1 {
    @SuppressWarnings({"UseSpecificCatch", "CallToPrintStackTrace"})
    public static void main(String[] args) {
        try {
            //Cria e abre um sequenciador
            Sequencer sequencer = MidiSystem.getSequencer();
            sequencer.open();

            //Cria uma nova seqência, e então, cria uma nova trilha com base nela 
            Sequence seq = new Sequence(Sequence.PPQ, 4);
            Track track = seq.createTrack();

            //Cria uma série de eventos
            for(int i = 5; i < 61; i++) {
                track.add(makeEvent(NOTE_ON, 1, i, 100, i));
                track.add(makeEvent(NOTE_OFF, 1, i, 100, i + 2));
            }

            //Inicia o programa
            sequencer.setSequence(seq);
            sequencer.setTempoInBPM(220);
            sequencer.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings({"UseSpecificCatch", "CallToPrintStackTrace"})
    public static MidiEvent makeEvent(int cmd, int channel, int one, int two, int tick) {
        MidiEvent event = null;
        try {
            ShortMessage e = new ShortMessage();
            e.setMessage(cmd, channel, one, two);
            event = new MidiEvent(e, tick);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return event;
    }
}