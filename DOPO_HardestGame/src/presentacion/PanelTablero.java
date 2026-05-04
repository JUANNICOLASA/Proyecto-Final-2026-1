package presentacion;

import dominio.Nivel;
import dominio.EnemigoBasico;
import dominio.Moneda;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;

/**
 * Componente gráfico responsable de renderizar el estado del juego, cargar recursos visuales
 * y capturar los eventos del teclado para controlar al jugador.
 */
public class PanelTablero extends JPanel implements ActionListener {
    private Nivel nivel;
    private Timer timer;
    private BufferedImage spriteJugador;
    private BufferedImage spriteEnemigo;
    private BufferedImage spriteMoneda;

    /**
     * Constructor que inicializa el nivel, carga los recursos visuales y configura
     * los listeners de eventos y el bucle principal de juego.
     */
    public PanelTablero() {
        nivel = new Nivel();
        cargarSprites();
        setBackground(new Color(180, 190, 255)); 
        
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_RIGHT || e.getKeyCode() == KeyEvent.VK_D) nivel.getJugador().setDireccion(1, 0);
                if (e.getKeyCode() == KeyEvent.VK_LEFT || e.getKeyCode() == KeyEvent.VK_A) nivel.getJugador().setDireccion(-1, 0);
                if (e.getKeyCode() == KeyEvent.VK_UP || e.getKeyCode() == KeyEvent.VK_W) nivel.getJugador().setDireccion(0, -1);
                if (e.getKeyCode() == KeyEvent.VK_DOWN || e.getKeyCode() == KeyEvent.VK_S) nivel.getJugador().setDireccion(0, 1);
            }
            @Override
            public void keyReleased(KeyEvent e) {
                nivel.getJugador().setDireccion(0, 0);
            }
        });

        timer = new Timer(16, this); 
        timer.start();
    }

    /**
     * Intenta cargar las imágenes asociadas a las entidades del juego.
     */
    private void cargarSprites() {
        try {
            spriteJugador = ImageIO.read(getClass().getResourceAsStream("/rojo.png"));
            spriteEnemigo = ImageIO.read(getClass().getResourceAsStream("/azul.png"));
            spriteMoneda = ImageIO.read(getClass().getResourceAsStream("/moneda.png"));
        } catch (Exception e) {
            System.out.println("No se encontraron los sprites. Revisa la carpeta resources.");
        }
    }

    /**
     * Ejecutado por el temporizador, actualiza la física del dominio y solicita redibujar el panel.
     *
     * @param e información sobre el evento de acción que invoca el método.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        nivel.actualizarFisicas();
        repaint();
    }

    /**
     * Pinta en el contexto gráfico todos los elementos del juego (escenario, entidades, interfaz).
     *
     * @param objeto utilizado para las operaciones de dibujo.
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        g.setColor(Color.WHITE);
        g.fillRect(150, 100, 500, 400);

        g.setColor(new Color(150, 255, 150));
        Rectangle zIni = nivel.getZonaInicio();
        Rectangle zFin = nivel.getZonaFin();
        g.fillRect(zIni.x, zIni.y, zIni.width, zIni.height);
        g.fillRect(zFin.x, zFin.y, zFin.width, zFin.height);

        g.setColor(Color.BLACK);
        g.drawRect(150, 100, 500, 400);
        g.drawRect(zIni.x, zIni.y, zIni.width, zIni.height);
        g.drawRect(zFin.x, zFin.y, zFin.width, zFin.height);

        for (Moneda m : nivel.getMonedas()) {
            if (!m.estaRecolectada()) {
                if (spriteMoneda != null) g.drawImage(spriteMoneda, m.getX(), m.getY(), 15, 15, null);
                else { g.setColor(Color.YELLOW); g.fillOval(m.getX(), m.getY(), 15, 15); }
            }
        }

        for (EnemigoBasico e : nivel.getEnemigos()) {
            if (spriteEnemigo != null) g.drawImage(spriteEnemigo, e.getX(), e.getY(), 15, 15, null);
            else { g.setColor(Color.BLUE); g.fillOval(e.getX(), e.getY(), 15, 15); }
        }

        if (spriteJugador != null) g.drawImage(spriteJugador, nivel.getJugador().getX(), nivel.getJugador().getY(), 20, 20, null);
        else { g.setColor(Color.RED); g.fillRect(nivel.getJugador().getX(), nivel.getJugador().getY(), 20, 20); }

        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.setColor(Color.BLACK);
        g.drawString("DEATHS: " + nivel.getMuertes(), 650, 30);
        
        if(nivel.isVictoria()){
            g.setColor(Color.GREEN);
            g.setFont(new Font("Arial", Font.BOLD, 50));
            g.drawString("¡NIVEL COMPLETADO!", 150, 300);
        }
    }
}