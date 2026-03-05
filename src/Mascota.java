public class Mascota {

    private int id;
    private String nombre;
    private String especie;
    private String estado;
    private DispositivoLocalizacion dispositivo;

    public Mascota(int id, String nombre, String especie, String estado) {
        this.id = id;
        this.nombre = nombre;
        this.especie = especie;
        this.estado = estado;
        this.dispositivo = null;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getEspecie() { return especie; }
    public String getEstado() { return estado; }
    public DispositivoLocalizacion getDispositivo() { return dispositivo; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setEspecie(String especie) { this.especie = especie; }
    public void setEstado(String estado) { this.estado = estado; }

    public void asignarDispositivo(String codigo, String estado) {
        this.dispositivo = new DispositivoLocalizacion(codigo, estado);
    }

    @Override
    public String toString() {
        String disp = (dispositivo != null) ? dispositivo.toString() : "Sin dispositivo asignado";
        return "Mascota { id=" + id
                + ", nombre='" + nombre + "'"
                + ", especie='" + especie + "'"
                + ", estado='" + estado + "'"
                + ", dispositivo=" + disp + " }";
    }
}