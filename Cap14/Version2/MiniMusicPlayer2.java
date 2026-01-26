import javax.sound.midi.*;
import static javax.sound.midi.ShortMessage.*;

public class MiniMusicPlayer2 {
    public static void main(String[] args) {
        MiniMusicPlayer2 mini = new MiniMusicPlayer2();
        mini.go();
    }

    @SuppressWarnings({"UseSpecificCatch", "CallToPrintStackTrace"})
    public void go() {
        try {
            Sequencer sequencer = MidiSystem.getSequencer();
            sequencer.open();

            //Guarda eventos com o sequenciador
            int eventsIWant[] = {127};
            //Printa "la" no console toda vez que adciona um evento novo
            sequencer.addControllerEventListener(event -> System.out.println("la"), eventsIWant);

            Sequence seq = new Sequence(Sequence.PPQ, 4);
            Track track = seq.createTrack();
            
            for(int i = 5; i < 61; i++) {
                track.add(makeEvent(NOTE_ON, 1, i, 100, i));
                //Lança um ControlerEvent para cada nota, para fins de tratamento de eventos
                track.add(makeEvent(CONTROL_CHANGE, 1, 127, 0, i));
                track.add(makeEvent(NOTE_OFF, 1, i, 100, i + 2));
            }

            sequencer.setSequence(seq);
            sequencer.setTempoInBPM(220);
            sequencer.start();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings({"UseSpecificCatch","CallToPrintStackTrace"})
    public static MidiEvent makeEvent(int cmd, int chnl, int one, int two, int tick) {
        MidiEvent event = null;

        try {
            ShortMessage message = new ShortMessage();
            message.setMessage(cmd, chnl, one, two);
            event = new MidiEvent(message, tick);
        } catch(Exception e) {
            e.printStackTrace();
        }
        
        return event;
    }
}
