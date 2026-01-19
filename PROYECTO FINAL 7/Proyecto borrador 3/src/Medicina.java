public class Medicina extends Producto {

    private String fechaVencimiento;

    public Medicina(String nombre, int stock, String fechaVencimiento) {
        super(nombre, stock);
        this.fechaVencimiento = fechaVencimiento;
    }

    public void setFechaVencimiento(String fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public String getFechaVencimiento() {
        return fechaVencimiento;
    }

    @Override
    public String toString() {
        return "\n===== MEDICINA =====" +
                super.toString() + "\nFecha de vencimiento: " + fechaVencimiento;
    }
}
