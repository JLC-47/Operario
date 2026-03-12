package entidades;

public class Operario {
	private String documento;
    private String nombre;
    private double sueldoBase;
    private int antiguedad;
    private double sueldoFinal;
    
    
    public Operario() {}

    public Operario(String documento, String nombre, double sueldoBase, int antiguedad) {
        this.documento = documento;
        this.nombre = nombre;
        this.sueldoBase = sueldoBase;
        this.antiguedad = antiguedad;
    }
    
    
    public String getDocumento() {
		return documento;
	}
    public void setDocumento(String documento) {
		this.documento = documento;
	}
    
    public String getNombre() {
		return nombre;
	}
    public void setNombre(String nombre) {
		this.nombre = nombre;
	}
    
    public double getSueldoBase() {
		return sueldoBase;
	}
    public void setSueldoBase(double sueldoBase) {
		this.sueldoBase = sueldoBase;
	}
    
    public int getAntiguedad() {
		return antiguedad;
	}
    public void setAntiguedad(int antiguedad) {
		this.antiguedad = antiguedad;
	}
    
    public double getSueldoFinal() {
		return sueldoFinal;
	}
    public void setSueldoFinal(double sueldoFinal) {
		this.sueldoFinal = sueldoFinal;
	}

}
