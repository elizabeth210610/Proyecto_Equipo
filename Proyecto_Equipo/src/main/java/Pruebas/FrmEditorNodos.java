package Pruebas;
import Componentes.PanelDibujo;
import javax.swing.*;
public class FrmEditorNodos extends JFrame {
    public FrmEditorNodos() {
        setTitle("Editor de Nodos");
        setSize(900, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        add(new PanelDibujo());
        setLocationRelativeTo(null);
        setVisible(true);
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(FrmEditorNodos::new);
    }
}
