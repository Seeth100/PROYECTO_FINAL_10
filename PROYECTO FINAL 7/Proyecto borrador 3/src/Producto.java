public class Producto {

    protected String nombre;
    protected int stock;

    public Producto(String nombre, int stock) {
        this.nombre = nombre;
        this.stock = stock;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getNombre() {
        return nombre;
    }

    public int getStock() {
        return stock;
    }

    public void incrementarStock(int cantidad) {
        stock += cantidad;
    }

    public void disminuirStock(int cantidad) {
        stock -= cantidad;
        if (stock < 0) {
            stock = 0;
        }
    }

    @Override
    public String toString() {
        return "\nNombre: " + nombre + "\nStock: " + stock;
    }
}
