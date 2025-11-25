package Componentes;
import java.awt.*;
public class Nodo {
    private int x, y;
    private String valor = "";
    private int radio = 35;
    public Nodo(int x, int y) {
        this.x = x;
        this.y = y;
    }
    public void dibujar(Graphics2D g) {
        GradientPaint gp = new GradientPaint(
                x - radio, y - radio,
                new Color(135, 206, 250),
                x + radio, y + radio,
                new Color(30, 144, 255)
        );
        g.setPaint(gp);
        g.fillOval(x - radio, y - radio, radio * 2, radio * 2);
        g.setColor(Color.BLACK);
        g.setStroke(new BasicStroke(2.5f));
        g.drawOval(x - radio, y - radio, radio * 2, radio * 2);
        if (!valor.isEmpty()) {
            g.setFont(new Font("Arial", Font.BOLD, 18));
            FontMetrics fm = g.getFontMetrics();
            int textX = x - fm.stringWidth(valor) / 2;
            int textY = y + fm.getAscent() / 2;
            g.drawString(valor, textX, textY);
        }
    }
    public boolean contiene(int mx, int my) {
        return Math.sqrt(Math.pow(mx - x, 2) + Math.pow(my - y, 2)) <= radio;
    }
    public void mover(int mx, int my) {
        this.x = mx;
        this.y = my;
    }
    public int getX() { return x; }
    public int getY() { return y; }
    public String getValor() { return valor; }
    public void setValor(String valor) { this.valor = valor; }
}
