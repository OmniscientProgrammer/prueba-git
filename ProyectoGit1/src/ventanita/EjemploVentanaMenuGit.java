package ventanita;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Clase que demuestra el uso de varios componentes de Swing: - JTabbedPane -
 * BorderLayout y GridLayout - Radio buttons, checkboxes - TextField, TextArea
 */
public class EjemploVentanaMenuGit extends JFrame {

	private static final long serialVersionUID = 1L;
	// Componentes principales
	private JTabbedPane tabbedPane;
	private JTextField nombreField;
	private JTextField emailField;
	private JTextArea comentariosArea;
	private ButtonGroup grupoGenero;
	private JMenuItem menuItemMostrar, menuItemLimpiar, menuItemSalir;
	private JTextField telefonoField, direccionField, ciudadField;
	private JRadioButton masculinoRadio, femeninoRadio, otroRadio;
	private JCheckBox javaCheck, pythonCheck, javascriptCheck, cppCheck;

	public EjemploVentanaMenuGit() {
		setupLayout();
		setupEventHandlers();
		pack();
	}

	private void setupLayout() {
		// Configuración básica de la ventana
		setTitle("Ejemplo de Componentes Swing");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		
		// crear menu aplicacion
		createMenu();		

		// Panel principal con BorderLayout
		setLayout(new BorderLayout());

		// Crear el JTabbedPane principal
		tabbedPane = new JTabbedPane();

		// Crear las pestañas
		crearPestanaDatos();
		crearPestanaPreferencias();
		crearPestanaComentarios();

		// Añadir componentes al frame principal
		add(tabbedPane, BorderLayout.CENTER);
		add(crearPanelBotones(), BorderLayout.SOUTH);
	}

	private void createMenu() {
		// Crear menú
		JMenuBar barraMenu = new JMenuBar();
		JMenu menuFichero = new JMenu("Fichero");
		barraMenu.add(menuFichero);
		
		menuItemMostrar = new JMenuItem("Mostrar");
		menuFichero.add(menuItemMostrar);
		
		menuItemLimpiar = new JMenuItem("Limpiar");
		menuFichero.add(menuItemLimpiar);
		
		menuItemSalir = new JMenuItem("Salir");
		menuFichero.add(menuItemSalir);
		
		setJMenuBar(barraMenu);
	}

	private void crearPestanaDatos() {
		JPanel panelDatos = new JPanel(new BorderLayout());

		// Panel superior con GridLayout para los campos de entrada
		JPanel panelCampos = new JPanel(new GridLayout(2, 3, 10, 10));
		panelCampos.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(),
				"Información Personal", TitledBorder.LEFT, TitledBorder.TOP));

		// Inicializar campos básicos aquí donde se usan
		nombreField = new JTextField(20);
		emailField = new JTextField(20);

		panelCampos.add(new JLabel("Nombre:"));
		panelCampos.add(nombreField);
		panelCampos.add(new JLabel("Email:"));
		panelCampos.add(emailField);
		
		// Panel central con más información personal
        JPanel panelInfoAdicional = new JPanel(new GridLayout(4, 2, 10, 10));
        panelInfoAdicional.setBorder(BorderFactory.createTitledBorder("Información Adicional"));
        
        // Inicializar campos adicionales aquí donde se usan
        telefonoField = new JTextField(15);
        direccionField = new JTextField(20);
        ciudadField = new JTextField(15);
        
        JComboBox<String> paisCombo = new JComboBox<>(new String[]{
            "Seleccionar país", "España", "México", "Argentina", "Colombia", 
            "Chile", "Perú", "Venezuela", "Ecuador", "Uruguay"
        });
        
        panelInfoAdicional.add(new JLabel("Teléfono:"));
        panelInfoAdicional.add(telefonoField);
        panelInfoAdicional.add(new JLabel("Dirección:"));
        panelInfoAdicional.add(direccionField);
        panelInfoAdicional.add(new JLabel("Ciudad:"));
        panelInfoAdicional.add(ciudadField);
        panelInfoAdicional.add(new JLabel("País:"));
        panelInfoAdicional.add(paisCombo);

		// Panel central con radio buttons - inicializar aquí donde se usan
		JPanel panelGenero = new JPanel();
		panelGenero.setLayout(new BoxLayout(panelGenero, BoxLayout.X_AXIS));
		panelGenero.setBorder(BorderFactory.createTitledBorder("Género"));
		
		masculinoRadio = new JRadioButton("Masculino");
		femeninoRadio = new JRadioButton("Femenino");
		otroRadio = new JRadioButton("Otro");
		grupoGenero = new ButtonGroup();
		grupoGenero.add(masculinoRadio);
		grupoGenero.add(femeninoRadio);
		grupoGenero.add(otroRadio);
		
		panelGenero.add(masculinoRadio);
		panelGenero.add(femeninoRadio);
		panelGenero.add(otroRadio);

		panelDatos.add(panelCampos, BorderLayout.NORTH);
		panelDatos.add(panelInfoAdicional, BorderLayout.CENTER);
		panelDatos.add(panelGenero, BorderLayout.SOUTH);

		tabbedPane.addTab("Datos Personales", panelDatos);
	}

	private void crearPestanaPreferencias() {
		JPanel panelPreferencias = new JPanel(new BorderLayout());

		// Panel con GridLayout para checkboxes - inicializar aquí donde se usan
		JPanel panelLenguajes = new JPanel(new GridLayout(2, 2, 10, 10));
		panelLenguajes.setBorder(BorderFactory.createTitledBorder("Lenguajes de Programación"));

		javaCheck = new JCheckBox("Java");
		pythonCheck = new JCheckBox("Python");
		javascriptCheck = new JCheckBox("JavaScript");
		cppCheck = new JCheckBox("C++");

		panelLenguajes.add(javaCheck);
		panelLenguajes.add(pythonCheck);
		panelLenguajes.add(javascriptCheck);
		panelLenguajes.add(cppCheck);

		// Panel adicional para demostrar más layouts
		JPanel panelOpciones = new JPanel(new GridLayout(3, 1));
		panelOpciones.setBorder(BorderFactory.createTitledBorder("Opciones Adicionales"));

		JCheckBox notificacionesCheck = new JCheckBox("Recibir notificaciones");
		JCheckBox newsletterCheck = new JCheckBox("Suscribirse al newsletter");
		JCheckBox actualizacionesCheck = new JCheckBox("Notificar actualizaciones");

		panelOpciones.add(notificacionesCheck);
		panelOpciones.add(newsletterCheck);
		panelOpciones.add(actualizacionesCheck);

		panelPreferencias.add(panelLenguajes, BorderLayout.CENTER);
		panelPreferencias.add(panelOpciones, BorderLayout.SOUTH);

		tabbedPane.addTab("Preferencias", panelPreferencias);
	}

	private void crearPestanaComentarios() {
		JPanel panelComentarios = new JPanel(new BorderLayout());

		JLabel labelComentarios = new JLabel("Comentarios adicionales:");
		labelComentarios.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

		// Inicializar comentariosArea aquí donde se usa
		comentariosArea = new JTextArea(5, 30);
		comentariosArea.setLineWrap(true);
		comentariosArea.setWrapStyleWord(true);

		JScrollPane scrollPane = new JScrollPane(comentariosArea);
		scrollPane.setBorder(BorderFactory.createTitledBorder("Área de Texto"));

		panelComentarios.add(labelComentarios, BorderLayout.NORTH);
		panelComentarios.add(scrollPane, BorderLayout.CENTER);

		tabbedPane.addTab("Comentarios", panelComentarios);
	}

	private JPanel crearPanelBotones() {
		JPanel panelBotones = new JPanel(new GridLayout(1, 3, 10, 10));
		panelBotones.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

		JButton botonMostrar = new JButton("Mostrar Datos");
		JButton botonLimpiar = new JButton("Limpiar");
		JButton botonSalir = new JButton("Salir");

		panelBotones.add(botonMostrar);
		panelBotones.add(botonLimpiar);
		panelBotones.add(botonSalir);

		return panelBotones;
	}

	private void setupEventHandlers() {
		// Buscar botones en el panel de botones
		Container panelBotones = (Container) ((BorderLayout) getContentPane().getLayout())
				.getLayoutComponent(BorderLayout.SOUTH);
		Component[] componentes = panelBotones.getComponents();

		JButton botonMostrar = (JButton) componentes[0];
		JButton botonLimpiar = (JButton) componentes[1];
		JButton botonSalir = (JButton) componentes[2];

		// Event handlers para los botones y menus
		ActionListener actionMostrar = new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				mostrarDatos();
			}
		};

		ActionListener actionLimpiar = new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				limpiarFormulario();
			}
		};

		ActionListener actionSalir = new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		};
		
		botonMostrar.addActionListener(actionMostrar);
		botonLimpiar.addActionListener(actionLimpiar);
		botonSalir.addActionListener(actionSalir);
		
		menuItemMostrar.addActionListener(actionMostrar);
		menuItemLimpiar.addActionListener(actionLimpiar);
		menuItemSalir.addActionListener(actionSalir);
	}

	private void mostrarDatos() {
		StringBuilder datos = new StringBuilder();
		datos.append("DATOS INGRESADOS:\n\n");

		// Datos personales
		datos.append("Nombre: ").append(nombreField.getText()).append("\n");
		datos.append("Email: ").append(emailField.getText()).append("\n");
		
		datos.append("Telefono: ").append(telefonoField.getText()).append("\n");
		datos.append("Direccion: ").append(direccionField.getText()).append("\n");
		datos.append("Ciudad: ").append(ciudadField.getText()).append("\n");

		// Género
		String genero = "No especificado";
		if (masculinoRadio.isSelected())
			genero = "Masculino";
		else if (femeninoRadio.isSelected())
			genero = "Femenino";
		else if (otroRadio.isSelected())
			genero = "Otro";
		datos.append("Género: ").append(genero).append("\n\n");

		// Lenguajes de programación
		datos.append("Lenguajes de programación:\n");
		if (javaCheck.isSelected())
			datos.append("- Java\n");
		if (pythonCheck.isSelected())
			datos.append("- Python\n");
		if (javascriptCheck.isSelected())
			datos.append("- JavaScript\n");
		if (cppCheck.isSelected())
			datos.append("- C++\n");

		// Comentarios
		String comentarios = comentariosArea.getText().trim();
		if (!comentarios.isEmpty()) {
			datos.append("\nComentarios:\n").append(comentarios);
		}

		// Mostrar en un diálogo
		JOptionPane.showMessageDialog(this, datos.toString(), "Datos del Formulario", JOptionPane.INFORMATION_MESSAGE);
	}

	private void limpiarFormulario() {
		// Limpiar campos de texto
		nombreField.setText("");
		emailField.setText("");
		comentariosArea.setText("");
		
		telefonoField.setText("");
		direccionField.setText("");
		ciudadField.setText("");

		// Limpiar radio buttons
		grupoGenero.clearSelection();

		// Limpiar checkboxes
		javaCheck.setSelected(false);
		pythonCheck.setSelected(false);
		javascriptCheck.setSelected(false);
		cppCheck.setSelected(false);

		// Volver a la primera pestaña
		tabbedPane.setSelectedIndex(0);
	}

	// Método main para probar la aplicación
	public static void main(String[] args) {
		new EjemploVentanaMenuGit().setVisible(true);
	}
}