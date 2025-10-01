package ventanita;

import java.awt.BorderLayout;

import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;

public class EjemploVentanaMenuGit extends JFrame {
	
	private static final long serialVersionUID = 1L;

    public EjemploVentanaMenuGit() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setTitle("Ejermplo Swing + Git");
        setSize(640, 480);
        setLocationRelativeTo(null);

        JMenuBar barraMenu = new JMenuBar();
        setJMenuBar(barraMenu);

        JMenu menuFichero = new JMenu("Fichero");
        barraMenu.add(menuFichero);

        JMenuItem itemMostrar = new JMenuItem("Mostrar");
        menuFichero.add(itemMostrar);

        JMenuItem itemLimpiar = new JMenuItem("Limpiar");
        menuFichero.add(itemLimpiar);

        JMenuItem itemSalir = new JMenuItem("Salir");
        menuFichero.add(itemSalir);

        JTabbedPane panelPrincipal = new JTabbedPane();
        add(panelPrincipal, BorderLayout.CENTER);
        
        JPanel panelDatosPersonales = new JPanel();
        
        
        
        
        
        JPanel panelPreferencias = new JPanel();
        JPanel panelComentarios = new JPanel();
        
        
        panelPrincipal.addTab("Datos Personales", panelDatosPersonales);
        panelPrincipal.addTab("Panel preferencias", panelPreferencias);
        panelPrincipal.addTab("Comentarios", panelComentarios);
        
        
        setVisible(true);

}

    public static void main(String[] args) {
        new EjemploVentanaMenuGit();

    }

}