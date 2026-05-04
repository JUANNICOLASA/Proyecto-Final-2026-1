package presentacion;

import javax.swing.JFrame;

/**
 * Contenedor principal de la aplicación gráfica.
 * Configura la ventana estándar y despliega el panel del tablero.
 */
public class VentanaJuego extends JFrame {
    
    /**
     * Constructor que inicializa los parámetros de la ventana y agrega el lienzo de dibujo.
     */
    public VentanaJuego() {
        setTitle("The DOPO Hardest Game");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setResizable(false);
        setLocationRelativeTo(null); 
        add(new PanelTablero());
    }

    /**
     * Método principal de ejecución. Inicia el hilo de la interfaz de usuario Swing.
     *
     * @param argumentos de línea de comandos.
     */
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            new VentanaJuego().setVisible(true);
        });
    }
}