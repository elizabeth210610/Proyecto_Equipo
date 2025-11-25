package Componentes;
import java.awt.*;
public class LineaConexion {
    private Nodo n1;
    private Nodo n2;
    public LineaConexion(Nodo n1, Nodo n2) {
        this.n1 = n1;
        this.n2 = n2;
    }
    public void dibujar(Graphics2D g) {
        g.setColor(Color.DARK_GRAY);
        g.setStroke(new BasicStroke(3));
        g.drawLine(n1.getX(), n1.getY(), n2.getX(), n2.getY());
    }
}
