package GB;

public class Boleta {
	private int cod;
	private String prod;
	private double precio;
	private double cant;
	public Boleta(int cod, String prod, double precio,double cant) {
		super();
		this.cod = cod;
		this.prod = prod;
		this.precio = precio;
		this.cant=cant;
	}
	public int getCod() {
		return cod;
	}
	public void setCod(int cod) {
		this.cod = cod;
	}
	public String getProd() {
		return prod;
	}
	public void setProd(String prod) {
		this.prod = prod;
	}
	public double getPrecio() {
		return precio;
	}
	public void setPrecio(double precio) {
		this.precio = precio;
	}
	public double getCant() {
		return cant;
	}
	public void setCant(double cant) {
		this.cant = cant;
	}
	

}
