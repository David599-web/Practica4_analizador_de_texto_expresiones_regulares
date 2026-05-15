package practica_4;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;

public class controller {
    private view vista;
    private model modelo;
    private ArchivoDAO dao;

    public controller(view vista, model modelo) {
        this.vista = vista;
        this.modelo = modelo;
        this.dao = new ArchivoDAO();
        
        cargarDesdeArchivo();

        this.vista.btnGuardar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    dao.guardarArchivo(vista.txtArchivo.getText());
                    JOptionPane.showMessageDialog(vista, "archivo actualizado correctamente");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(vista, "error al guardar: " + ex.getMessage());
                }
            }
        });


        this.vista.btnAnalizar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String texto = vista.txtArchivo.getText();
                String regex = vista.txtRegEx.getText();
                
                List<String> resultados = modelo.buscarRegEx(texto, regex);
                
                vista.txtContador.setText(String.valueOf(resultados.size()));
                vista.txtListado.setText(String.join("\n", resultados));
            }
        });
    }

    private void cargarDesdeArchivo() {
        try {
            vista.txtArchivo.setText(dao.leerArchivo());
        } catch (Exception e) {
            vista.txtArchivo.setText("");
            System.err.println("No se pudo leer el archivo inicial. Asegúrese de que existe src/doc/datos.txt");
        }
    }

    public static void main(String[] args) {
        view v = new view();
        model m = new model();
        new controller(v, m);
        v.setVisible(true);
    }
}
