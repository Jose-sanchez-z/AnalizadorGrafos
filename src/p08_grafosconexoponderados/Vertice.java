/* UNIVERSIDAD DE PAMPLONA
    Ingeniería de Sistemas - Estructuras Computacionales Discretas: Grafos
    M.Sc. Luis Armando Portilla Granados
    Actualizado octubre de 2026
    Pinta vértices
 */
package p08_grafosconexoponderados;

import java.awt.Graphics2D;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Color;

/**
 *
 * @author usuario
 */
public class Vertice {

    private int x;
    private int y;
    private final String nombreV;
    private Color colorOriginal;
    private Color color;
    
     private static final int DIAMETRO = 20;

    public Vertice(int x, int y, int i, Color color) {
        this.x = x;
        this.y = y;
        this.nombreV = Character.toString((char) (65 + i));
        this.color = color;
    }

    public void pintaVertice(Graphics2D g) {
        Graphics2D g2d = (Graphics2D) g.create();
        
        // Dibuja el círculo del vértice.
        g2d.setColor(getColor());
        g2d.fillOval(x - DIAMETRO/2, y - DIAMETRO/2, DIAMETRO, DIAMETRO);
        // Centra el nombre dentro del círculo para que se lea sobre el fondo.
        g2d.setColor(Color.BLACK);
        g2d.setFont(g2d.getFont().deriveFont(Font.BOLD));
        FontMetrics medidas = g2d.getFontMetrics();
        int textoX = x - medidas.stringWidth(nombreV) / 2;
        int textoY = y + (medidas.getAscent() - medidas.getDescent()) / 2;
        g2d.drawString(nombreV, textoX, textoY);
        
        g2d.dispose();
    }

    /**
     * @return the x
     */
    public int getX() {
        return x;
    }

    /**
     * @return the y
     */
    public int getY() {
        return y;
    }

    /**
     * @return the nombre
     */
    public String getNombreV() {
        return nombreV;
    }

    /**
     * @return the D
     */
    public static int getDIAMETRO() {
        return DIAMETRO;
    }

    /**
     * @param x the x to set
     */
    public void setX(int x) {
        this.x = x;
    }

    /**
     * @param y the y to set
     */
    public void setY(int y) {
        this.y = y;
    }

    /**
     * @return the color
     */
    public Color getColor() {
        return color;
    }

    /**
     * @param color the color to set
     */
    public void setColor(Color color) {
        this.color = color;
    }

    /**
     * @return the colorOriginal
     */
    public Color getColorOriginal() {
        return colorOriginal;
    }

    /**
     * @param colorOriginal the colorOriginal to set
     */
    public void setColorOriginal(Color colorOriginal) {
        this.colorOriginal = colorOriginal;
    }
}
