package analizador;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class VentanaAnalizador extends JFrame implements ActionListener {

    private JTextField campoRuta;
    private JTextField campoTexto;
    private JButton botonExaminar;
    private JButton botonAnalizar;
    private JButton botonBuscar;
    private JTextArea areaResultados;

    private AnalizadorArchivos analizador;

    public VentanaAnalizador() {
        setTitle("Analizador de Sistema de Archivos");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        analizador = new AnalizadorArchivos();

        JPanel panelSuperior = new JPanel(new GridLayout(2, 3, 5, 5));

        panelSuperior.add(new JLabel("Ruta del directorio:"));
        campoRuta = new JTextField();
        panelSuperior.add(campoRuta);
        botonExaminar = new JButton("Examinar");
        botonExaminar.addActionListener(this);
        panelSuperior.add(botonExaminar);

        panelSuperior.add(new JLabel("Texto a buscar:"));
        campoTexto = new JTextField();
        panelSuperior.add(campoTexto);

        JPanel panelBotones = new JPanel(new GridLayout(1, 2, 5, 5));
        botonAnalizar = new JButton("Analizar");
        botonAnalizar.addActionListener(this);
        panelBotones.add(botonAnalizar);
        botonBuscar = new JButton("Buscar");
        botonBuscar.addActionListener(this);
        panelBotones.add(botonBuscar);
        panelSuperior.add(panelBotones);

        add(panelSuperior, BorderLayout.NORTH);

        areaResultados = new JTextArea();
        areaResultados.setEditable(false);
        add(new JScrollPane(areaResultados), BorderLayout.CENTER);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == botonExaminar) {
            examinarCarpeta();
        } else if (e.getSource() == botonAnalizar) {
            analizarDirectorio();
        } else if (e.getSource() == botonBuscar) {
            buscarPorNombre();
        }
    }

    private void examinarCarpeta() {
        JFileChooser selector = new JFileChooser();
        selector.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        int opcion = selector.showOpenDialog(this);
        if (opcion == JFileChooser.APPROVE_OPTION) {
            campoRuta.setText(selector.getSelectedFile().getAbsolutePath());
        }
    }

    private void analizarDirectorio() {
        String ruta = campoRuta.getText().trim();
        if (!analizador.rutaValida(ruta)) {
            JOptionPane.showMessageDialog(this, "La ruta no existe o no es un directorio valido.");
            return;
        }
        analizador.reiniciarConteo();
        analizador.contarArchivos(new File(ruta));
        areaResultados.setText(analizador.resumen());
    }

    private void buscarPorNombre() {
        String ruta = campoRuta.getText().trim();
        if (!analizador.rutaValida(ruta)) {
            JOptionPane.showMessageDialog(this, "La ruta no existe o no es un directorio valido.");
            return;
        }
        String texto = campoTexto.getText().trim();
        if (texto.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese un texto de busqueda.");
            return;
        }
        String resultado = analizador.buscarArchivos(new File(ruta), texto);
        if (resultado.isEmpty()) {
            areaResultados.setText("No se encontraron archivos que coincidan con los criterios.");
        } else {
            areaResultados.setText(resultado);
        }
    }
}
