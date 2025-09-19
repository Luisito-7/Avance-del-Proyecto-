package GB;

import java.util.ArrayList;

public class Productos {
	private ArrayList<Boleta> prod;

    public ArrayList<ProdB> car;

    public Productos() {
        prod = new ArrayList<>();
        car = new ArrayList<>();

        Add(new Boleta(1010, "COCA COLA", 3.5, 100));
        Add(new Boleta(1020, "INKA COLA", 3.5, 100));
        Add(new Boleta(2030, "OREO", 1.0, 200));
        Add(new Boleta(105, "KG DE FIDEOS", 2.0, 50));
        Add(new Boleta(4025, "ATÚN", 4.5, 30));
        Add(new Boleta(4023, "PASTA DE TOMATE", 1.5, 30));
    }
public void Add(Boleta b) {
	prod.add(b);
}
public int Tamaño() {
	return prod.size();
}
public Boleta Devolver(int cod) {
    for (Boleta b : prod) {
        if (b.getCod() == cod) {
            return b;
        }
    }
    return null; 
}
public Boleta Buscar(int cod) {
    for (Boleta b : prod) {
        if (b.getCod() == cod) {
            return b;
        }
    }
    return null; 
}
public void Eliminar (Boleta x) {
	prod.remove(x);
}
public void Ac(ProdB pb) {
    car.add(pb);
}
public void limpiarC() {
    car.clear();
}
public ArrayList<ProdB> LlamarCar() {
    return car;
}
}
