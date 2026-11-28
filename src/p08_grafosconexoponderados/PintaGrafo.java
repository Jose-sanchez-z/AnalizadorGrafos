/* UNIVERSIDAD DE PAMPLONA
    Ingeniería de Sistemas - Estructuras Computacionales Discretas: Grafos
    M.Sc. Luis Armando Portilla Granados
    Actualizado octubre de 2026
    Pintar grafos simples con paint
 */

package p08_grafosconexoponderados;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.ArrayList;
import javax.swing.JPanel;
// PintaGrafo es la clase que define cómo se dibuja el grafo
// PintaGrafo se encarga de representar gráficamente el estado actual del grafo, dibujando sus vértices y aristas en el panel de la interfaz.
public class PintaGrafo extends JPanel { // Define un panel gráfico personalizado que hereda de JPanel para dibujar y representar visualmente los vértices y las aristas de un grafo.
    // final: las referencias a las listas no van a cambiar, solamente cambiará su contenido
    private final ArrayList<Vertice> vertices;
    private final ArrayList<Arista> aristas;
    
    private boolean dirigido;
    private boolean ponderado = true;

    public void setTipo(boolean dirigido, boolean ponderado) {
        this.dirigido = dirigido;
        this.ponderado = ponderado;
    }

    public PintaGrafo(ArrayList<Vertice> vertices, ArrayList<Arista> aristas) {
        this.vertices = vertices;
        this.aristas = aristas;
    }
    // Dibuja el grafo en el panel, configurando la calidad gráfica, representando primero las aristas y luego los vértices para mantener estos últimos visibles sobre las conexiones.
    @Override
    protected void paintComponent(Graphics g) { //El método original en la clase JComponent está definido exactamente así:protected void paintComponent(Graphics g)
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g.create(); // .create() crea una copia del contexto gráfico
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        // Dibujar todas las aristas primero
        for (Arista a : aristas) {
            boolean reciproca = false;
            if (dirigido) {
                for (Arista otra : aristas) {
                    if (a.getV1() == otra.getV2() && a.getV2() == otra.getV1()) {
                        reciproca = true;
                        break;
                    }
                }
            }
            a.pintaArista(g2d, dirigido, ponderado, reciproca);
        }
        // Dibujar todos los vértices encima
        for (Vertice v : vertices) {
            v.pintaVertice(g2d);
        }
        g2d.dispose(); // sirve para liberar los recursos asociados al objeto Graphics2D cuando usted crea una copia
    }
}
