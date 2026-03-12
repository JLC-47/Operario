package clases;

import entidades.Operario;

public class Procesos {
	public double calcularAumento(Operario op) {
        double sueldo = op.getSueldoBase();
        int años = op.getAntiguedad();
        double resultado = sueldo;

        
        if (sueldo < 500 && años >= 10) {
            resultado = sueldo * 1.20;
        } 
        
        else if (sueldo < 500 && años < 10) {
            resultado = sueldo * 1.05;
        }
        
        
        return resultado;
    }

}
