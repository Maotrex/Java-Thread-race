
import javax.swing.JProgressBar;

public class DuThread extends Thread{

    public DuThread (int milisegundos, JProgressBar progressBar){
        this.milisegundos = milisegundos;
        this.progressBar = progressBar;
        valor = 0;
    }
    @Override
    public void run(){
        try {
            while(true){
            sleep ((long)milisegundos);
            if (valor == 100){
                valor = 0;
            }
            progressBar.setValue(valor);
            ++valor;
            }
        } catch (Exception e) {
        }
    

    }

    public int getMilisegundos(){
        return milisegundos;
    }

    public void setMilisegundos(int milisegundos){
        this.milisegundos = milisegundos;
    }

    private int valor;
    private int milisegundos;
    private JProgressBar progressBar;

}
