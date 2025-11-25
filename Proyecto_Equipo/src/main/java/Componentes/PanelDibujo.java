package Componentes;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
public class PanelDibujo extends JPanel {
    private ArrayList<Nodo> nodos = new ArrayList<>();
    private ArrayList<LineaConexion> lineas = new ArrayList<>();
    private Nodo nodoSeleccionado = null;
    private boolean moviendo = false;
    private Nodo nodoInicioLinea = null;
    private Point lineaTemporal = null;
    public PanelDibujo() {
        setBackground(new Color(245, 245, 245));
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                Nodo nodo = getNodoEn(e.getX(), e.getY());
                // CLICK IZQUIERDO
                if (SwingUtilities.isLeftMouseButton(e)) {
                    // CLICK EN NODO
                    if (nodo != null) {
                        // EDITAR VALOR
                        if (!e.isShiftDown()) {
                            String nuevo = JOptionPane.showInputDialog("Ingresa una letra:");
                            if (nuevo != null && !nuevo.isEmpty()) {
                                nodo.setValor(nuevo.substring(0, 1));
                            }
                        }
                        // CONECTAR NODOS (SHIFT + ARRASTRAR)
                        else {
                            nodoInicioLinea = nodo;
                            lineaTemporal = new Point(e.getX(), e.getY());
                        }
                    } else {
                        // CREAR NUEVO NODO
                        nodos.add(new Nodo(e.getX(), e.getY()));
                    }
                }
                // CLICK DERECHO = MOVER NODO
                else if (SwingUtilities.isRightMouseButton(e)) {
                    if (nodo != null) {
                        nodoSeleccionado = nodo;
                        moviendo = true;
                    }
                }
                repaint();
            }
            @Override
            public void mouseReleased(MouseEvent e) {
                // Finalizar movimiento
                moviendo = false;
                nodoSeleccionado = null;
                // Finalizar conexión con SHIFT
                if (nodoInicioLinea != null && lineaTemporal != null) {
                    Nodo destino = getNodoEn(e.getX(), e.getY());
                    if (destino != null && destino != nodoInicioLinea) {
                        lineas.add(new LineaConexion(nodoInicioLinea, destino));
                    }
                    nodoInicioLinea = null;
                    lineaTemporal = null;
                }
                repaint();
            }
        });
        addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                // MOVER NODO CON CLICK DERECHO
                if (moviendo && nodoSeleccionado != null) {
                    nodoSeleccionado.mover(e.getX(), e.getY());
                }
                // LINEA TEMPORAL DE CONEXIÓN
                if (nodoInicioLinea != null) {
                    lineaTemporal = new Point(e.getX(), e.getY());
                }
                repaint();
            }
        });
    }
    private Nodo getNodoEn(int x, int y) {
        for (Nodo n : nodos) {
            if (n.contiene(x, y)) return n;
        }
        return null;
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        // Activar anti-aliasing para que se vea más bonito
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        // Primero dibujar líneas
        for (LineaConexion l : lineas)
            l.dibujar(g2);
        // Línea temporal mientras se arrastra con SHIFT
        if (nodoInicioLinea != null && lineaTemporal != null) {
            g2.setColor(new Color(0, 0, 0, 120));
            g2.setStroke(new BasicStroke(2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g2.drawLine(nodoInicioLinea.getX(), nodoInicioLinea.getY(), lineaTemporal.x, lineaTemporal.y);
        }
        // Luego dibujar nodos
        for (Nodo n : nodos)
            n.dibujar(g2);
    }
}
