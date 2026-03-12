package clases;

import java.util.HashMap;

import javax.swing.JOptionPane;

import entidades.Operario;

public class ModeloDatos {
    private HashMap<String, Operario> operariosMap = new HashMap<>();

    public String registrar(Operario op) {
        if (operariosMap.containsKey(op.getDocumento())) return "Ya existe";
	        operariosMap.put(op.getDocumento(), op);
	        return "ok";
    	}
    

    public String obtenerReporte() {
        String report = "NÓMINA REGISTRADA:\n";
        for (Operario o : operariosMap.values()) {
            report += o.getNombre() + " (Doc: " + o.getDocumento() + ") -> $" + o.getSueldoFinal() + "\n";
        }
        return report;
    }
}