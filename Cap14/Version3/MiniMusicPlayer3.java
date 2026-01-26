import java.awt.*;
import java.util.Random;
import javax.sound.midi.*;
import static javax.sound.midi.ShortMessage.CONTROL_CHANGE;
import static javax.sound.midi.ShortMessage.NOTE_OFF;
import static javax.sound.midi.ShortMessage.NOTE_ON;
import javax.swing.*;

public class MiniMusicPlayer3 {
    private MyDrawPanel panel;
    //Cria um gerador de número aleatório para ser usado pelo programa
    private Random random = new Random();

    public static void main(String[] args) {
        MiniMusicPlayer3 mini = new MiniMusicPlayer3();
        mini.go();    
    }

    public void go() {
        //Monta a janela
        setUpGui();

        try {
            //Inicializa o sequencer e o abre
            Sequencer sequencer = MidiSystem.getSequencer();
            sequencer.open();
            //Adciona o painel a lista de listeners
            sequencer.addControllerEventListener(panel, new int[]{127});

            //Cria uma sequência
            Sequence seq = new Sequence(Sequence.PPQ, 4);
            //Cria uma trilha com base na sequência criada
            Track track = seq.createTrack();

            int note;
            for(int i = 0; i < 60; i++) {
                //Gera uma nota aleatória
                note = random.nextInt(50) + 1;

                track.add(makeEvent(NOTE_ON, 1, note, 100, i));
                //Lança um evento toda vez que uma nota é tocada
                track.add(makeEvent(CONTROL_CHANGE, 1, 127, 0, i));
                track.add(makeEvent(NOTE_OFF, 1, note, 100, i + 2));
            }

            //Coloca a sequência no sequencer
            sequencer.setSequence(seq);
            //Coloca o tempo da batida do sequencer
            sequencer.setTempoInBPM(120);
            //Começa a tocar a música
            sequencer.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //Método para construir a janela 
    public void setUpGui() {
        JFrame frame = new JFrame("My First Music Video");
        panel = new MyDrawPanel();

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setContentPane(panel);
        frame.setBounds(30, 30, 300, 300);
        frame.setVisible(true);
    }

    public static MidiEvent makeEvent(int cmd, int chnl, int one, int two, int tick) {
        MidiEvent event = null;

        //Tenta criar um MidiEvent
        try {
            ShortMessage msg = new ShortMessage();
            msg.setMessage(cmd, chnl, one, two);
            event = new MidiEvent(msg, tick);

        } catch (Exception e) {
            e.printStackTrace();
        }

        //Retorna o MidiEvent criado
        return event;
    }

    //Classe interna que desenhará na janela e servirá de listener
    class MyDrawPanel extends JPanel implements ControllerEventListener {
        //Fica true se houver um evento
        private boolean msg = false;

        //Coloca msg como sendo true se houver um evento
        @Override
        public void controlChange(ShortMessage event) {
            msg = true;
            repaint();
        }

        //Esse método só fará algo se houver um evento
        @Override
        public void paintComponent(Graphics g) {
            if(msg) {
                //Cria valores RGB aleatórios
                int red = random.nextInt(250);
                int green = random.nextInt(250);
                int blue = random.nextInt(250);

                //Cria uma cor com base nos valores RGB gerados
                g.setColor(new Color(red, green, blue));

                //Gera as dimensões do retângulo
                int height = random.nextInt(120) + 10;
                int width = random.nextInt(120) + 10;

                //Gera as coordenadas do retângulo
                int xPos = random.nextInt(40) + 10;
                int yPos = random.nextInt(40) + 10;

                //Pinta o retângulo com as dimensões geradas, nas coordenadas geradas
                g.fillRect(xPos, yPos, width, height);
                msg = false;
            }
        }
    }
}
