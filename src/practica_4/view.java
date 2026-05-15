package practica_4;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;

public class view extends JFrame {
    private static final long serialVersionUID = 1L;
    public JTextArea txtArchivo, txtListado;
    public JTextField txtRegEx, txtContador;
    public JButton btnGuardar, btnAnalizar;

    public view() {
        setTitle("Practica 4 - Analizador MVC");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 500, 650);
        
        JPanel contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(15, 15, 15, 15));
        contentPane.setLayout(new GridLayout(2, 1, 0, 20));
        setContentPane(contentPane);

        JPanel pnlArchivo = new JPanel(new BorderLayout(5, 5));
        
        JLabel lblTituloArchivo = new JLabel("Archivo de texto", SwingConstants.CENTER);
        lblTituloArchivo.setFont(new Font("Arial", Font.BOLD, 14));
        lblTituloArchivo.setBorder(new EmptyBorder(0, 0, 10, 0)); 
        pnlArchivo.add(lblTituloArchivo, BorderLayout.NORTH);
        
        txtArchivo = new JTextArea();
        txtArchivo.setLineWrap(true);
        pnlArchivo.add(new JScrollPane(txtArchivo), BorderLayout.CENTER);
        
        btnGuardar = new JButton("GUARDAR");
        JPanel pnlBotonesArc = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        pnlBotonesArc.add(btnGuardar);
        pnlArchivo.add(pnlBotonesArc, BorderLayout.SOUTH);

        JPanel pnlAnalizarPrincipal = new JPanel(new BorderLayout());
        
        JLabel lblTituloAnalizar = new JLabel("Analizar datos", SwingConstants.CENTER);
        lblTituloAnalizar.setFont(new Font("Arial", Font.BOLD, 14));
        lblTituloAnalizar.setBorder(new EmptyBorder(0, 0, 10, 0));
        pnlAnalizarPrincipal.add(lblTituloAnalizar, BorderLayout.NORTH);

        JPanel pnlAnalizarCampos = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        pnlAnalizarCampos.add(new JLabel("EXPRESIÓN REGULAR"), gbc);
        
        txtRegEx = new JTextField();
        gbc.gridx = 1; gbc.weightx = 1.0;
        pnlAnalizarCampos.add(txtRegEx, gbc);
        
        btnAnalizar = new JButton("...");
        gbc.gridx = 2; gbc.weightx = 0;
        pnlAnalizarCampos.add(btnAnalizar, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        pnlAnalizarCampos.add(new JLabel("Número de palabras encontradas"), gbc);
        
        txtContador = new JTextField();
        txtContador.setEditable(false);
        gbc.gridx = 1;
        pnlAnalizarCampos.add(txtContador, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        pnlAnalizarCampos.add(new JLabel("Listado de palabras:"), gbc);
        
        txtListado = new JTextArea(6, 20);
        txtListado.setEditable(false);
        gbc.gridx = 1; gbc.gridwidth = 2;
        pnlAnalizarCampos.add(new JScrollPane(txtListado), gbc);

        pnlAnalizarPrincipal.add(pnlAnalizarCampos, BorderLayout.CENTER);

        contentPane.add(pnlArchivo);
        contentPane.add(pnlAnalizarPrincipal);
    }
}