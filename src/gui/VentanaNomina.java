package gui;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import clases.ModeloDatos;
import clases.Procesos;
import entidades.Operario;

public class VentanaNomina extends JFrame implements ActionListener {
    private JTextField txtDoc, txtNombre, txtSueldo, txtAntiguedad;
    private JButton btnCalcular, btnLimpiar, btnReporte;
    private JLabel lblResultado;
    private Procesos procesos = new Procesos();
    private ModeloDatos modelo = new ModeloDatos();

    public VentanaNomina() {
        setTitle("Sistema Talento Humano");
        setSize(450, 450);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        iniciarComponentes();
    }

    private void iniciarComponentes() {
        JLabel t = new JLabel("CONTROL DE AUMENTOS", SwingConstants.CENTER);
        t.setFont(new Font("Tahoma", Font.BOLD, 18));
        t.setBounds(10, 20, 410, 30);
        add(t);

        
        txtDoc = agregarCampo("Documento:", 70);
        txtNombre = agregarCampo("Nombre:", 110);
        txtSueldo = agregarCampo("Sueldo:", 150);
        txtAntiguedad = agregarCampo("Antigüedad:", 190);

        lblResultado = new JLabel("Resultado: ", SwingConstants.CENTER);
        lblResultado.setBounds(10, 240, 410, 30);
        add(lblResultado);

        
        btnCalcular = new JButton("Calcular");
        btnCalcular.setBounds(50, 300, 100, 30);
        btnCalcular.addActionListener(this);
        add(btnCalcular);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(165, 300, 100, 30);
        btnLimpiar.addActionListener(this);
        add(btnLimpiar);

        btnReporte = new JButton("Reporte");
        btnReporte.setBounds(280, 300, 100, 30);
        btnReporte.addActionListener(this);
        add(btnReporte);
    }

    private JTextField agregarCampo(String label, int y) {
        JLabel lbl = new JLabel(label);
        lbl.setBounds(50, y, 100, 25);
        add(lbl);
        JTextField tf = new JTextField();
        tf.setBounds(160, y, 180, 25);
        add(tf);
        return tf;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnCalcular) calcular();
        if (e.getSource() == btnLimpiar) limpiar();
        if (e.getSource() == btnReporte) JOptionPane.showMessageDialog(this, modelo.obtenerReporte());
    }
    
    private void calcular() {
        try {
           
            Operario op = new Operario();
            op.setDocumento(txtDoc.getText());
            op.setNombre(txtNombre.getText());
            op.setSueldoBase(Double.parseDouble(txtSueldo.getText()));
            op.setAntiguedad(Integer.parseInt(txtAntiguedad.getText()));

           
            double sFinal = procesos.calcularAumento(op);
            op.setSueldoFinal(sFinal);

            
            String respuesta = modelo.registrar(op);

            if (respuesta.equals("ok")) {
                lblResultado.setText("Sueldo Final: $" + sFinal);
                lblResultado.setForeground(Color.BLUE);
                JOptionPane.showMessageDialog(this, "Operario registrado con éxito.");
            } else {
                
                JOptionPane.showMessageDialog(this, respuesta, "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: Verifique que sueldo y antigüedad sean números.");
        }
    }




    	private void limpiar() {
    	txtDoc.setText("");
    	txtNombre.setText("");
    	txtSueldo.setText("");
    	txtAntiguedad.setText("");
    	lblResultado.setText("Resultado: ");
    	lblResultado.setForeground(Color.BLACK);
    	
    	}
}
