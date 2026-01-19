public class EquipoQuirurgico extends Producto {

    private String estado; // operativo, mantenimiento, fuera de servicio

    public EquipoQuirurgico(String nombre, int stock, String estado) {
        super(nombre, stock);
        this.estado = estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getEstado() {
        return estado;
    }

    @Override
    public String toString() {
        return "\n===== EQUIPO QUIRURGICO =====" +
                super.toString() + "\nEstado: " + estado;
    }
}
