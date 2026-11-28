/* UNIVERSIDAD DE PAMPLONA
    Ingeniería de Sistemas - Estructuras Computacionales Discretas: Grafos
    M.Sc. Luis Armando Portilla Granados
    Actualizado octubre de 2026
    Pinta aristas poderadas
 */
package p08_grafosconexoponderados;

import java.awt.Graphics2D;
import java.awt.Color;
import java.awt.BasicStroke;

public class Arista {

    private final Vertice v1;
    private final Vertice v2;
    private final int peso;
    private final String nombreA;
    private Color color;
    
    private static final float GROSOR = 3.0f;

    public Arista(Vertice v1, Vertice v2, int p, Color color) {
        this.v1 = v1;
        this.v2 = v2;
        this.peso = p;
        this.nombreA = v1.getNombreV() + v2.getNombreV();
        this.color = color;
    }

    public void pintaArista(Graphics2D g) {
        pintaArista(g, false, true, false);
    }

    public void pintaArista(Graphics2D g, boolean dirigido, boolean ponderado, boolean reciproca) {
        Graphics2D g2d = (Graphics2D) g.create();
        
        double dx = v2.getX() - v1.getX();
        double dy = v2.getY() - v1.getY();
        double largo = Math.hypot(dx, dy);
        if (largo == 0) {
            g2d.dispose();
            return;
        }

        double ux = dx / largo;
        double uy = dy / largo;
        // Las dos aristas recíprocas se separan para distinguir ambas flechas.
        int separacion = reciproca ? 6 : 0;
        double x1 = v1.getX() - uy * separacion;
        double y1 = v1.getY() + ux * separacion;
        double x2 = v2.getX() - uy * separacion;
        double y2 = v2.getY() + ux * separacion;
        g2d.setColor(getColor());
        g2d.setStroke(new BasicStroke(GROSOR));

        if (dirigido) {
            int radio = Vertice.getDIAMETRO() / 2;
            double distancia = Math.sqrt(radio * radio - separacion * separacion);
            x2 -= ux * distancia;
            y2 -= uy * distancia;
            double baseX = x2 - ux * 11;
            double baseY = y2 - uy * 11;
            g2d.fillPolygon(
                    new int[]{(int) x2, (int) (baseX - uy * 5), (int) (baseX + uy * 5)},
                    new int[]{(int) y2, (int) (baseY + ux * 5), (int) (baseY - ux * 5)}, 3);
        }
        g2d.drawLine((int) x1, (int) y1, (int) x2, (int) y2);

        if (ponderado) {
            String etiqueta = "[" + peso + "]";
            int ancho = g2d.getFontMetrics().stringWidth(etiqueta);
            int distancia = reciproca ? 11 : 9;
            int x = (int) ((x1 + x2) / 2 - uy * distancia) - ancho / 2;
            int y = (int) ((y1 + y2) / 2 + ux * distancia) + 4;
            g2d.setColor(new Color(30, 36, 46));
            g2d.fillRoundRect(x - 3, y - 12, ancho + 6, 16, 5, 5);
            g2d.setColor(Color.WHITE);
            g2d.drawString(etiqueta, x, y);
        }

        g2d.dispose();
    }

    /**
     * @return the n1
     */
    public Vertice getV1() {
        return v1;
    }

    /**
     * @return the n2
     */
    public Vertice getV2() {
        return v2;
    }
    
    /**
     * @return the peso
     */
    public int getPeso() {
        return peso;
    }

    /**
     * @return the nombreA
     */
    public String getNombreA() {
        return nombreA;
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
}
