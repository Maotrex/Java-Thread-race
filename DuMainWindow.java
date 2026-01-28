import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JProgressBar;

public class DuMainWindow extends JFrame implements ActionListener {
    private JProgressBar progresbar1;
    private JProgressBar progresbar2;
    private JButton starButton;
    private Thread t1;
    private Thread t2;

    public DuMainWindow() {
        super("Multi-threading Progress Race");

        progresbar1 = progressBarNew();
        progresbar2 = progressBarNew();
        starButton = new JButton("Iniciar");

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(3, 1));
        setSize(400, 300);
        setLocationRelativeTo(null);

        add(progresbar1);
        add(progresbar2);
        add(starButton);

        starButton.addActionListener(this);
    }

    private JProgressBar progressBarNew() {
        JProgressBar progressBar = new JProgressBar();
        progressBar.setStringPainted(true);
        progressBar.setValue(0);
        return progressBar;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // Verificamos si los hilos ya existen y están vivos para no duplicarlos
        if ((t1 == null || !t1.isAlive()) && (t2 == null || !t2.isAlive())) {
            
            // Instanciamos los Runnables
            DuThread task1 = new DuThread(50, progresbar1);
            DuThread task2 = new DuThread(100, progresbar2);

            // Los envolvemos en objetos Thread
            t1 = new Thread(task1);
            t2 = new Thread(task2);

            t1.start();
            t2.start();
            
            starButton.setEnabled(false); // Desactivamos el botón para evitar clics múltiples
            starButton.setText("Corriendo...");
        }
    }
}